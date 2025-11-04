import Foundation

struct GrowthPercentileResult {
    var heightPercentile: Double?
    var weightPercentile: Double?
    var headCircumferencePercentile: Double?
}

protocol GrowthPercentileService {
    func percentiles(for measurement: Measurement, child: Child) -> GrowthPercentileResult
}

struct LMSGrowthPercentileService: GrowthPercentileService {
    private let referenceLoader: GrowthReferenceLoader

    init(referenceLoader: GrowthReferenceLoader = JSONGrowthReferenceLoader()) {
        self.referenceLoader = referenceLoader
    }

    func percentiles(for measurement: Measurement, child: Child) -> GrowthPercentileResult {
        // TODO: Implement LMS-based calculation once reference tables are available.
        // Return placeholder values until data assets are populated.
        GrowthPercentileResult(
            heightPercentile: nil,
            weightPercentile: nil,
            headCircumferencePercentile: nil
        )
    }
}

protocol GrowthReferenceLoader {
    func lmsParameters(for metric: GrowthMetric, sex: Sex, ageInMonths: Double) -> LMSParameters?
}

struct LMSParameters {
    let l: Double
    let m: Double
    let s: Double
}

enum GrowthMetric: String, CaseIterable {
    case height
    case weight
    case headCircumference
}

struct JSONGrowthReferenceLoader: GrowthReferenceLoader {
    func lmsParameters(for metric: GrowthMetric, sex: Sex, ageInMonths: Double) -> LMSParameters? {
        // Stub returning nil until reference fixtures are provided.
        nil
    }
}
