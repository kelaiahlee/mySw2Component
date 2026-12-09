package components.steamLibrary;


/**
 * Customized JUnit test fixture for {@code SteamLibrary1L}.
 **/
public final class SteamLibrary1LTest extends SteamLibraryTest {

    @Override
    protected SteamLibrary constructorTest() {
        return new SteamLibrary1L();
    }
}

