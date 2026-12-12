# Contributing to DOTFLUX

Thanks for considering a contribution!

## Guidelines
1. Keep Jetpack Glance AppWidget as the widget framework; do not replace it with hand-built RemoteViews.
2. Put shared visual values in DesignTokens.kt and palette selection in ThemeEngine.kt.
3. Keep rendering lightweight. Glance content is a snapshot; do not add timers or continuous animation loops.
4. Use WorkManager for deferrable periodic work and respect Android scheduling limits.
5. Run `./gradlew clean assembleDebug` before submitting a pull request.
6. Test resizing and rendering on a real launcher when possible.
7. Document new permissions, dependencies and user-visible changes.

## Pull requests
Use a focused title, explain the motivation, list tests performed, and attach screenshots for UI changes where practical.
