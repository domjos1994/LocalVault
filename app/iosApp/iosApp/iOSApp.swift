import SwiftUI

@main
struct iOSApp: App {
    init() {
        KoinKt.doInitKoin()   // siehe Hinweis unten
    }


    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
