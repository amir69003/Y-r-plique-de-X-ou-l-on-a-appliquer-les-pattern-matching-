package fr.univ_lyon1.info.m1.microblog.model;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;
//import static org.hamcrest.MatcherAssert.assertThat;
//import static org.hamcrest.Matchers.contains;
//import static org.hamcrest.Matchers.is;
import org.junit.jupiter.api.Test;



/**
 *  Test the message of my application.
 */
public final class TestMessage {

        private Message m1;
        private Message m2;
        private Message m3;

        /**
         *  Function to setup messages.
         */
        @BeforeEach
        public void setUp() {
                m1 = new Message("");
                m2 = new Message("Un message pas vide");
                m3 = new Message("ABDCS");
        }

        /**
         *  Function to test Normal messages.
         */
        @Test
        public void testNormalString() {
                assertEquals("Un message pas vide", m2.getContent());
                assertEquals("ABDCS", m3.getContent());
        }

        /**
         *  Function to test Empty messages.
         */
        @Test
        public void testEmptyString() {
                assertEquals("", m1.getContent());
        }

}
