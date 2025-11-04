import SwiftUI
import SwiftData

struct ChildListView: View {
    @StateObject var viewModel: ChildListViewModel
    @EnvironmentObject private var sessionController: SessionController

    var body: some View {
        NavigationStack {
            Group {
                if viewModel.children.isEmpty {
                    EmptyChildrenView()
                        .frame(maxWidth: .infinity)
                        .padding(.vertical, 32)
                } else {
                    List {
                        ForEach(viewModel.children) { child in
                            NavigationLink {
                                ChildDetailView(
                                    child: child,
                                    viewModel: ChildDetailViewModel(child: child, dataStore: viewModel.dataStore)
                                )
                            } label: {
                                ChildRowView(child: child)
                            }
                        }
                        .onDelete(perform: viewModel.deleteChild)
                    }
                }
            }
            .navigationTitle(String(localized: "Children"))
            .toolbar {
                ToolbarItem(placement: .topBarLeading) {
                    Button(String(localized: "Sign Out")) {
                        sessionController.signOut()
                    }
                }
                ToolbarItem(placement: .topBarTrailing) {
                    Button {
                        viewModel.isPresentingAddChild = true
                    } label: {
                        Label(String(localized: "Add Child"), systemImage: "plus")
                            .labelStyle(.iconOnly)
                    }
                }
            }
            .sheet(isPresented: $viewModel.isPresentingAddChild) {
                NavigationStack {
                    ChildFormView { child in
                        viewModel.addChild(child)
                    }
                }
            }
            .alert(item: $viewModel.alert) { item in
                Alert(title: Text(item.title), message: Text(item.message), dismissButton: .default(Text("OK")))
            }
        }
    }
}

private struct ChildRowView: View {
    let child: Child

    var body: some View {
        VStack(alignment: .leading) {
            Text(child.name)
                .font(.headline)
            HStack {
                Text(child.birthDate, format: .dateTime.year().month().day())
                if child.isPreterm {
                    Text(String(localized: "Preterm"))
                        .font(.caption)
                        .padding(.horizontal, 6)
                        .padding(.vertical, 2)
                        .background(.blue.opacity(0.1), in: Capsule())
                }
            }
            .font(.subheadline)
            .foregroundStyle(.secondary)
        }
    }
}

private struct EmptyChildrenView: View {
    var body: some View {
        VStack(spacing: 16) {
            Image(systemName: "figure.and.child.holdinghands")
                .font(.system(size: 44))
                .foregroundStyle(.blue)
            VStack(spacing: 4) {
                Text(String(localized: "No Records"))
                    .font(.headline)
                Text(String(localized: "Tap the plus button to add your first child."))
                    .font(.subheadline)
                    .multilineTextAlignment(.center)
                    .foregroundStyle(.secondary)
                    .padding(.horizontal)
            }
        }
        .frame(maxWidth: .infinity)
    }
}
