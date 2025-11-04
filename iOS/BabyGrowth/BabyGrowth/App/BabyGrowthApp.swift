import SwiftUI
import SwiftData

@main
struct BabyGrowthApp: App {
    @StateObject private var dataStore = GrowthDataStore()
    @StateObject private var sessionController = SessionController()

    var body: some Scene {
        WindowGroup {
            Group {
                if sessionController.isAuthenticated {
                    ChildListView(viewModel: ChildListViewModel(dataStore: dataStore))
                        .environmentObject(sessionController)
                } else {
                    LoginView(viewModel:
                                LoginViewModel(sessionController: sessionController))
                }
            }
            .modelContainer(dataStore.container)
        }
    }
}
