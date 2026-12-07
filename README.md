# CUBE RUSH

**CUBE RUSH**, published under the **NextGenX** brand, is a fast-paced, one-thumb 3D endless runner. Dodge obstacles, switch lanes, jump, slide and slam through an ever-faster neon track.

## Gameplay
- Swipe left or right to switch lanes.
- Swipe up to jump over low obstacles.
- Swipe down to slide under overhead bars.
- Swipe down in mid-air to slam back to the ground.
- Chase your best score as the track gets faster.

## App identity
- Brand: NextGenX
- Android application ID: `com.nextgenx.cuberush`
- Version: 1.0.3 (version code 23)

## Ads
Google Mobile Ads Next-Gen SDK is integrated with Google's official sample app and test ad unit IDs.

- Adaptive banner: main menu, gameplay, and hosted level/mode pages.
- Interstitial: player-initiated pause, game over, restart/between runs, and exit; 90-second frequency cap.
- Rewarded: 250 free coins from the main menu, double the run's already-banked coin total, and one revive stock followed by a fresh run.
- Rewards are granted only from the SDK's earned-reward callback. If no test ad is ready, the game continues without granting a reward.
- **Test ads only**: these IDs do not generate revenue. Before production monetization, register the app in AdMob, replace all sample IDs, and complete required consent, privacy-policy, and store disclosures.

## Android build
Build the Android app with:

```bash
./gradlew assembleDebug
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Credits and license
CUBE RUSH is a rebranded derivative of [Cube Run by Eve-146T](https://github.com/Eve-146T/cube-run), built with libGDX. This derivative retains the **GNU General Public License v3.0**. See [LICENSE](LICENSE) and preserve the original copyright and license notices when redistributing.
