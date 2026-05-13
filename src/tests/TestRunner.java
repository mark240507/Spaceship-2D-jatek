package tests;

public class TestRunner {
    public static void main(String[] args){
        StatisticTest statisticTest = new StatisticTest();
        statisticTest.cleanUp();
        statisticTest.testDefaultValuesWhenFileMissing();
        statisticTest.testWriteCreatesFile();
        statisticTest.testWriteAndLoad();
        statisticTest.testSerialVersionUIDConstantPresent();

        MenuTest menuTest = new MenuTest();
        menuTest.setup();
        menuTest.testLabelsInitializedCorrectly();
        menuTest.testMenuButtonsExist();
        menuTest.testMenuLayoutSetup();
        menuTest.testRenderAddsComponentsToRoot();
        menuTest.testStatsButtonHasActionListener();
        menuTest.testExitButtonHasActionListener();
        menuTest.testGameButtonHasActionListener();

        StatisticsMenuTest statisticsMenuTest = new StatisticsMenuTest();
        statisticsMenuTest.setup();
        statisticsMenuTest.testLayoutsAreCorrect();
        statisticsMenuTest.testExitButtonExists();
        statisticsMenuTest.testTableExistsAndHasCorrectData();
        statisticsMenuTest.testTableFontIsCorrect();
        statisticsMenuTest.testRenderBuildsComponentHierarchy();

        GameTest gameTest = new GameTest();
        gameTest.setup();
        gameTest.testGameInitialization();
        gameTest.testRenderReplacesContentPane();
        gameTest.testBackgroundImageLoaded();
        gameTest.testLog2Function();
        gameTest.testMovingObjectsMovesAsteroids();
        gameTest.testMovingObjectsMovesBullets();
        gameTest.testSaveUpdatesStatistics();
        gameTest.testKeyPressedAddsBulletOnSpace();
        gameTest.testPlayerMovementKeys();

        System.out.println("All tests passed!");
    }
}
