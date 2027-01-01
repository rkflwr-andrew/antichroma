# antichroma

antichroma is a legacy fabric mod which fixes an issue of old versions of Minecraft on ARM macOS: before Minecraft 1.6, the red and blue color channels of Minecraft are inverted in windowed mode, causing the game to be shown in an incorrect color state.

| Before | After |
|:------:|:-----:|
| ![Red and blue swapped](docs/before.png) | ![Correct colors](docs/after.png) |

Antichroma renders the window to a texture and re-inverts it before it gets shown, which is sort of a "patch" to this issue. It's not a fix to the base cause but it's probably good enough.

Currently only for mc 1.3-1.5.2. I might make a version for release versions of Minecraft before 1.3 sometime in the future.

made by zelario12 (rkflwr-andrew)