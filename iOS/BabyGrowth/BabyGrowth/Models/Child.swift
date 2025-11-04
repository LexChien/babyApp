import Foundation
import SwiftData

@Model
final class Child {
    @Attribute(.unique) var id: UUID
    var name: String
    var birthDate: Date
    var sex: Sex
    var isPreterm: Bool
    var notes: String?
    @Relationship(deleteRule: .cascade, inverse: \Measurement.childReference) var measurements: [Measurement] = []

    init(
        id: UUID = UUID(),
        name: String,
        birthDate: Date,
        sex: Sex,
        isPreterm: Bool = false,
        notes: String? = nil
    ) {
        self.id = id
        self.name = name
        self.birthDate = birthDate
        self.sex = sex
        self.isPreterm = isPreterm
        self.notes = notes
    }
}

enum Sex: String, Codable, CaseIterable, Identifiable {
    case female
    case male

    var id: String { rawValue }

    var localizedTitle: String {
        switch self {
        case .female: return String(localized: "Female")
        case .male: return String(localized: "Male")
        }
    }
}
