package com.mindera.rocketscience.feature_spacex.utils

import androidx.test.espresso.intent.Intents
import org.junit.rules.TestRule
import org.junit.runners.model.Statement

class IntentsRule : TestRule {
    override fun apply(base: Statement, description: org.junit.runner.Description): Statement {
        return object : Statement() {
            override fun evaluate() {
                Intents.init()
                try {
                    base.evaluate()
                } finally {
                    Intents.release()
                }
            }
        }
    }
}