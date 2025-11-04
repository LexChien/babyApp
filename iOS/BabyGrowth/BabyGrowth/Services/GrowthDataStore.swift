import Foundation
import SwiftData

@MainActor
protocol GrowthDataStoreProtocol {
    var container: ModelContainer { get }
    func addChild(_ child: Child) throws
    func deleteChild(_ child: Child) throws
    func addMeasurement(
        for child: Child,
        date: Date,
        heightCm: Double?,
        weightKg: Double?,
        headCircumferenceCm: Double?,
        note: String?,
        source: MeasurementSource
    ) throws
    func deleteMeasurement(_ measurement: Measurement) throws
}

@MainActor
final class GrowthDataStore: ObservableObject, GrowthDataStoreProtocol {
    let container: ModelContainer

    init(inMemory: Bool = false) {
        let schema = Schema([
            Child.self,
            Measurement.self
        ])

        let configuration = ModelConfiguration(schema: schema, isStoredInMemoryOnly: inMemory)
        // TODO: Configure shared App Group identifier once entitlements are added.

        do {
            container = try ModelContainer(for: schema, configurations: [configuration])
        } catch {
            fatalError("Failed to initialize ModelContainer: \(error)")
        }
    }

    func addChild(_ child: Child) throws {
        container.mainContext.insert(child)
        try container.mainContext.save()
    }

    func deleteChild(_ child: Child) throws {
        container.mainContext.delete(child)
        try container.mainContext.save()
    }

    func addMeasurement(
        for child: Child,
        date: Date,
        heightCm: Double?,
        weightKg: Double?,
        headCircumferenceCm: Double?,
        note: String?,
        source: MeasurementSource
    ) throws {
        let measurement = Measurement(
            childReference: child,
            date: date,
            heightCm: heightCm,
            weightKg: weightKg,
            headCircumferenceCm: headCircumferenceCm,
            note: note,
            source: source
        )
        child.measurements.append(measurement)
        container.mainContext.insert(measurement)
        try container.mainContext.save()
    }

    func deleteMeasurement(_ measurement: Measurement) throws {
        container.mainContext.delete(measurement)
        try container.mainContext.save()
    }
}
