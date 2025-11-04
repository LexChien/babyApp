import Foundation
import SwiftData

@MainActor
final class ChildDetailViewModel: ObservableObject {
    @Published var measurementDate = Date()
    @Published var heightText = ""
    @Published var weightText = ""
    @Published var headCircumferenceText = ""
    @Published var note = ""
    @Published var alert: AlertItem?

    private let dataStore: GrowthDataStoreProtocol
    private let child: Child

    init(child: Child, dataStore: GrowthDataStoreProtocol) {
        self.child = child
        self.dataStore = dataStore
    }

    func submitMeasurement() {
        let height = Double(heightText)
        let weight = Double(weightText)
        let head = Double(headCircumferenceText)

        guard height != nil || weight != nil || head != nil else {
            alert = AlertItem(title: "No Values", message: "Enter at least one measurement.")
            return
        }

        do {
            try dataStore.addMeasurement(
                for: child,
                date: measurementDate,
                heightCm: height,
                weightKg: weight,
                headCircumferenceCm: head,
                note: note.isEmpty ? nil : note,
                source: .manual
            )
            resetForm()
        } catch {
            alert = AlertItem(title: "Save Failed", message: error.localizedDescription)
        }
    }

    func deleteMeasurement(_ measurement: Measurement) {
        do {
            try dataStore.deleteMeasurement(measurement)
        } catch {
            alert = AlertItem(title: "Delete Failed", message: error.localizedDescription)
        }
    }

    private func resetForm() {
        measurementDate = Date()
        heightText = ""
        weightText = ""
        headCircumferenceText = ""
        note = ""
    }
}
