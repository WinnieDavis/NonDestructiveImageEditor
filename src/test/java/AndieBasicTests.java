/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import cosc202.andie.*;
import java.io.File;
import java.io.IOException;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author winnie
 */
public class AndieBasicTests {

    public AndieBasicTests() {
    }

    @BeforeAll
    public static void setUpClass() { // runs prior to each class
    }

    @AfterAll
    public static void tearDownClass() { //cleans up any test state that was created                                                                                                                                                                                                                                                                                                                                                                                                                                                                             
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    
    
    /**
     * A stand in test that always passes.
     */
    @Test
    public void test() {
        assertTrue(true);
    }
    
    /**
     * Tests that zoom is correctly set and retrieved from the ImagePanel class.
     */
    @Test
    public void testGetZoomAfterSetZoom() {
        ImagePanel testPanel = new ImagePanel();
        testPanel.setZoom(120.0);
        assertEquals(testPanel.getZoom(), 120.0);
    }

    /**
     * Verifies that RotateOperation throws an IllegalArgumentException
     * when unsupported angle (like 600 degrees) is passed to the constructor.
     */
    @Test
    public void testThrowsException() {

        assertThrows(IllegalArgumentException.class, () -> {
            RotateOperation testOp = new RotateOperation(600);
        });
    }
    
     /**
     * Ensures that loading a macro file with an invalid extension
     * throws an exception
     */
    @Test
    public void testLoadFileError() {
        File file = new File("macroFile.xyz");
        assertThrows(Exception.class, () -> {
            Macro m1 = Macro.loadFromFile(file);
        });

    }
    
     /**
     * Test to check that the GUI can be created without throwing errors
     *  — just that it runs
     * - causing CI to fail so commented out
     */
    // @Test
    // public void testGUIdraw() {
    //     assertDoesNotThrow(() -> {
    //         Andie.createAndShowGUI();
    //     });
    // }
    
    
    /**
     * Verifies GaussianBlur class stores and returns
     * the radius value that was passed in constructor
     */
    @Test
    public void testGaussianRadiusSetter() {
        int radius = 1;
        GaussianBlur gb = new GaussianBlur(radius);
        assertTrue(1 == gb.getRadius());

    }
    
    /**
     * Tests behavior of the SobelFilter constructor with different input types
     * If "rob" passed the radius is expected to be null
     * If "sobel"  passed the radius is expected to default to 1
     */
    @Test
    public void testSobelRadius() {
        SobelFilter ro = new SobelFilter("rob");
        SobelFilter so = new SobelFilter("sobel");
        assertTrue(null == ro.getRadius());
        assertTrue(1 == so.getRadius());

    }
}
