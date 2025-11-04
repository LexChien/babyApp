import XCTest

final class BabyGrowthUITests: XCTestCase {
    func testLaunchShowsChildList() throws {
        let app = XCUIApplication()
        app.launch()
        XCTAssertTrue(app.navigationBars["Children"].waitForExistence(timeout: 5))
    }
}
