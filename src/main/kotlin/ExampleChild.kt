class ExampleChild : ExampleParent() {
    override fun examples(): Set<String> {
        return setOf("hello", "kotlin")
    }
}
