import SharedUI
import SwiftUI
import UIKit

@main
struct BlankApp: App {
    var body: some Scene {
        WindowGroup {
            ComposeView()
        }
    }
}

private struct ComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}
