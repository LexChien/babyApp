import Foundation
import SwiftData

@Model
final class Measurement {
    @Attribute(.unique) var id: UUID
    @Relationship var childReference: Child
    var date: Date
    var heightCm: Double?
    var weightKg: Double?
    var headCircumferenceCm: Double?
    var note: String?
    var source: MeasurementSource

    init(
        id: UUID = UUID(),
        childReference: Child,
        date: Date,
        heightCm: Double? = nil,
        weightKg: Double? = nil,
        headCircumferenceCm: Double? = nil,
        note: String? = nil,
        source: MeasurementSource = .manual
    ) {
        self.id = id
        self.childReference = childReference
        self.date = date
        self.heightCm = heightCm
        self.weightKg = weightKg
        self.headCircumferenceCm = headCircumferenceCm
        self.note = note
        self.source = source
    }
}

enum MeasurementSource: String, Codable, CaseIterable, Identifiable {
    case manual
    case imported
    case synced

    var id: String { rawValue }

    var localizedTitle: String {
        switch self {
        case .manual:
            return String(localized: "Manual Entry")
        case .imported:
            return String(localized: "Imported CSV")
        case .synced:
            return String(localized: "Cloud Synced")
        }
    }
}

extension Measurement {
    var hasAnyValue: Bool {
        heightCm != nil || weightKg != nil || headCircumferenceCm != nil
    }
}
