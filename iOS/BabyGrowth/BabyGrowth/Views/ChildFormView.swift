import SwiftUI

struct ChildFormView: View {
    @Environment(\.dismiss) private var dismiss

    @State private var name: String = ""
    @State private var birthDate: Date = .now
    @State private var sex: Sex = .female
    @State private var isPreterm: Bool = false
    @State private var notes: String = ""

    var onSave: (Child) -> Void

    var body: some View {
        Form {
            Section(String(localized: "Profile")) {
                TextField(String(localized: "Name"), text: $name)
                DatePicker(String(localized: "Birth Date"), selection: $birthDate, displayedComponents: .date)
                Picker(String(localized: "Sex"), selection: $sex) {
                    ForEach(Sex.allCases) { sex in
                        Text(sex.localizedTitle).tag(sex)
                    }
                }
                Toggle(String(localized: "Preterm"), isOn: $isPreterm)
            }

            Section(String(localized: "Notes")) {
                TextField(String(localized: "Notes"), text: $notes, axis: .vertical)
                    .lineLimit(3, reservesSpace: true)
            }
        }
        .navigationTitle(String(localized: "New Child"))
        .toolbar {
            ToolbarItem(placement: .topBarTrailing) {
                Button(String(localized: "Save")) {
                    let child = Child(
                        name: name.trimmingCharacters(in: .whitespacesAndNewlines),
                        birthDate: birthDate,
                        sex: sex,
                        isPreterm: isPreterm,
                        notes: notes.isEmpty ? nil : notes
                    )
                    onSave(child)
                    dismiss()
                }
                .disabled(name.trimmingCharacters(in: .whitespacesAndNewlines).isEmpty)
            }

            ToolbarItem(placement: .topBarLeading) {
                Button(String(localized: "Cancel")) {
                    dismiss()
                }
            }
        }
    }
}
