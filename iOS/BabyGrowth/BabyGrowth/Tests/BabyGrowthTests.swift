import XCTest
@testable import BabyGrowth

final class BabyGrowthTests: XCTestCase {
    func testMeasurementHasAnyValue() {
        let child = Child(name: "Test", birthDate: .now, sex: .male)
        let empty = Measurement(childReference: child, date: .distantPast)
        XCTAssertFalse(empty.hasAnyValue)

        let withHeight = Measurement(childReference: child, date: .now, heightCm: 50)
        XCTAssertTrue(withHeight.hasAnyValue)
    }
}
