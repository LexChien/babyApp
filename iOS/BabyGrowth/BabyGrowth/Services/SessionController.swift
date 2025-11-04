import Foundation

@MainActor
final class SessionController: ObservableObject {
    @Published private(set) var isAuthenticated = false
    @Published var errorMessage: String?

    private let validUsername = "user"
    private let validPassword = "1234"

    func signIn(username: String, password: String) {
        guard username == validUsername, password == validPassword else {
            errorMessage = String(localized: "Invalid credentials. Try again.")
            isAuthenticated = false
            return
        }
        errorMessage = nil
        isAuthenticated = true
    }

    func signOut() {
        isAuthenticated = false
        errorMessage = nil
    }
}
