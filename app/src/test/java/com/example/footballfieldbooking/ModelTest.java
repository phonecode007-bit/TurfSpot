package com.example.footballfieldbooking;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import com.example.footballfieldbooking.models.Model;

public class ModelTest {

    @Test
    public void testCalculateBookingTotal_WithDiscount_Passes() {
        // Arrange: 10.0 OMR * 2 hours = 20.0 OMR. 10% discount applies = 18.0 OMR.
        Model model = new Model();
        double hourlyRate = 10.0;
        int hours = 2;
        double expected = 18.0; 

        // Act
        double actual = model.calculateBookingTotal(hourlyRate, hours);

        // Assert
        assertEquals("Calculation should include 10% discount for 2 hours.", expected, actual, 0.001);
    }
}
