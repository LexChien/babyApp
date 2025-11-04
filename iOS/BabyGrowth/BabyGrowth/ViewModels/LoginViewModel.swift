import Foundation

@MainActor
final class LoginViewModel: ObservableObject {
    @Published var username: String = ""
    @Published var password: String = ""
    @Published var alert: AlertItem?

    private let sessionController: SessionController

    init(sessionController: SessionController) {
        self.sessionController = sessionController
    }

    var canSubmit: Bool {
        !username.trimmingCharacters(in: .whitespaces).isEmpty && !password.isEmpty
    }

    func signIn() {
        sessionController.signIn(username: username, password: password)
        if let message = sessionController.errorMessage {
            alert = AlertItem(title: String(localized: "Login Failed"), message: message)
        }
    }
}
