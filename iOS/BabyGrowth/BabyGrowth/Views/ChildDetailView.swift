import SwiftUI
import SwiftData

struct ChildDetailView: View {
    let child: Child
    @ObservedObject var viewModel: ChildDetailViewModel

    init(child: Child, viewModel: ChildDetailViewModel) {
        self.child = child
        self.viewModel = viewModel
    }

    private var sortedMeasurements: [Measurement] {
        child.measurements.sorted { $0.date > $1.date }
    }

    var body: some View {
        List {
            Section(String(localized: "Add Measurement")) {
                MeasurementForm(viewModel: viewModel)
            }

            Section(String(localized: "History")) {
                if sortedMeasurements.isEmpty {
                    EmptyMeasurementsView()
                        .frame(maxWidth: .infinity)
                        .listRowInsets(.init(top: 24, leading: 0, bottom: 24, trailing: 0))
                        .listRowBackground(Color.clear)
                } else {
                    ForEach(sortedMeasurements) { measurement in
                        MeasurementRow(measurement: measurement)
                            .swipeActions(edge: .trailing) {
                                Button(role: .destructive) {
                                    viewModel.deleteMeasurement(measurement)
                                } label: {
                                    Label(String(localized: "Delete"), systemImage: "trash")
                                }
                            }
                    }
                }
            }
        }
        .navigationTitle(String(localized: "Measurements"))
        .alert(item: $viewModel.alert) { item in
            Alert(title: Text(item.title), message: Text(item.message), dismissButton: .default(Text("OK")))
        }
    }
}

private struct MeasurementForm: View {
    @ObservedObject var viewModel: ChildDetailViewModel

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            DatePicker(String(localized: "Date"), selection: $viewModel.measurementDate, displayedComponents: .date)
            HStack {
                TextField(String(localized: "Height (cm)"), text: $viewModel.heightText)
                    .keyboardType(.decimalPad)
                TextField(String(localized: "Weight (kg)"), text: $viewModel.weightText)
                    .keyboardType(.decimalPad)
            }
            TextField(String(localized: "Head Circumference (cm)"), text: $viewModel.headCircumferenceText)
                .keyboardType(.decimalPad)
            TextField(String(localized: "Note"), text: $viewModel.note, axis: .vertical)
            Button(String(localized: "Save Measurement"), action: viewModel.submitMeasurement)
                .buttonStyle(.borderedProminent)
                .frame(maxWidth: .infinity, alignment: .trailing)
        }
        .textFieldStyle(.roundedBorder)
    }
}

private struct MeasurementRow: View {
    let measurement: Measurement

    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            Text(measurement.date, style: .date)
                .font(.subheadline)
                .foregroundStyle(.secondary)
            HStack(spacing: 12) {
                if let height = measurement.heightCm {
                    MeasurementBadge(title: "Height", value: height, unit: "cm")
                }
                if let weight = measurement.weightKg {
                    MeasurementBadge(title: "Weight", value: weight, unit: "kg")
                }
                if let head = measurement.headCircumferenceCm {
                    MeasurementBadge(title: "Head", value: head, unit: "cm")
                }
            }
            if let note = measurement.note {
                Text(note)
                    .font(.footnote)
                    .foregroundStyle(.secondary)
            }
        }
        .padding(.vertical, 6)
    }
}

private struct MeasurementBadge: View {
    let title: String
    let value: Double
    let unit: String

    var body: some View {
        VStack(alignment: .leading, spacing: 2) {
            Text(title)
                .font(.caption)
                .foregroundStyle(.secondary)
            Text("\(value.formatted(.number.precision(.fractionLength(1)))) \(unit)")
                .font(.headline)
        }
        .padding(8)
        .background(.gray.opacity(0.1), in: RoundedRectangle(cornerRadius: 8, style: .continuous))
    }
}

private struct EmptyMeasurementsView: View {
    var body: some View {
        VStack(spacing: 12) {
            Image(systemName: "chart.line.uptrend.xyaxis")
                .font(.system(size: 40))
                .foregroundStyle(.blue)
            Text(String(localized: "No Measurements"))
                .font(.headline)
            Text(String(localized: "Add a measurement to see trend data."))
                .font(.subheadline)
                .multilineTextAlignment(.center)
                .foregroundStyle(.secondary)
                .padding(.horizontal)
        }
        .padding(.vertical, 16)
    }
}
