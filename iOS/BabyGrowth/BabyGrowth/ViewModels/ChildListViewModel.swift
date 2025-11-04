import Foundation
import SwiftData

@MainActor
final class ChildListViewModel: ObservableObject {
    @Published private(set) var children: [Child] = []
    @Published var isPresentingAddChild = false
    @Published var alert: AlertItem?

    let dataStore: GrowthDataStoreProtocol
    private let context: ModelContext

    init(dataStore: GrowthDataStoreProtocol) {
        self.dataStore = dataStore
        self.context = dataStore.container.mainContext
        Task { await loadChildren() }
    }

    func loadChildren() async {
        do {
            let descriptor = FetchDescriptor<Child>(sortBy: [SortDescriptor(\Child.name)])
            children = try context.fetch(descriptor)
        } catch {
            alert = AlertItem(title: "Load Failed", message: error.localizedDescription)
        }
    }

    func addChild(_ child: Child) {
        do {
            try dataStore.addChild(child)
            Task { await loadChildren() }
        } catch {
            alert = AlertItem(title: "Save Failed", message: error.localizedDescription)
        }
    }

    func deleteChild(at offsets: IndexSet) {
        for index in offsets {
            let child = children[index]
            do {
                try dataStore.deleteChild(child)
            } catch {
                alert = AlertItem(title: "Delete Failed", message: error.localizedDescription)
                break
            }
        }
        Task { await loadChildren() }
    }
}
