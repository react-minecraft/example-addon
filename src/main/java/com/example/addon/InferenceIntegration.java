package com.example.addon;

import com.g4vrk.react.api.extension.environment.AddonEnvironment;
import com.g4vrk.react.inference.api.InferenceAPI;
import org.jetbrains.annotations.NotNull;

/**
 * Uses classes from the inference RCP after React links its exported API.
 */
final class InferenceIntegration {

    static void logModels(final @NotNull AddonEnvironment environment) {

        final InferenceAPI inference = environment.services().require(ExampleBootstrap.INFERENCE, InferenceAPI.class);
        environment.logger().info("Inference models: {}", inference.modelIds());

    }

}
