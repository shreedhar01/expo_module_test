package expo.modules.mymodule

import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition

open class MyModule : Module() {
    override fun definition() = ModuleDefinition {
        Name("MyModule")
        Function("hello") { name: String ->
            "Hello $name from MyModule!"
        }
    }
}

class AnotherModule : MyModule() {
    override fun definition() = ModuleDefinition {
        Name("AnotherModule")
        Function("add") { a: Int, b: Int ->
            addImpl(a, b)
        }
    }
    private fun addImpl(a: Int, b: Int): Int {
        return a + b
    }
}