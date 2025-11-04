import SwiftUI

struct LoginView: View {
    @ObservedObject var viewModel: LoginViewModel

    var body: some View {
        NavigationStack {
            Form {
                Section(String(localized: "Account")) {
                    TextField(String(localized: "Username"), text: $viewModel.username)
                        .textContentType(.username)
                        .autocapitalization(.none)
                        .disableAutocorrection(true)
                    SecureField(String(localized: "Password"), text: $viewModel.password)
                        .textContentType(.password)
                }

                Section {
                    Button(String(localized: "Sign In")) {
                        viewModel.signIn()
                    }
                    .disabled(!viewModel.canSubmit)
                }
            }
            .navigationTitle(String(localized: "Sign In"))
        }
        .alert(item: $viewModel.alert) { item in
            Alert(title: Text(item.title), message: Text(item.message), dismissButton: .default(Text("OK")))
        }
    }
}
