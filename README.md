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
- Support: nextgenxmarketingagency@gmail.com

## Advertising configuration

The Android project uses Google's Google Mobile Ads Next-Gen SDK and the publisher-provided AdMob identifiers below. **A successful build does not mean that live ads are approved, serving, or earning revenue.**

| Format | AdMob identifier | Current code status |
|---|---|---|
| App | `ca-app-pub-2409245129826558~4289988275` | Configured in SDK initialization |
| Banner | `ca-app-pub-2409245129826558/1239998151` | Adaptive banner request configured |
| Interstitial | `ca-app-pub-2409245129826558/9768837829` | Preload and display helper configured |
| Rewarded | `ca-app-pub-2409245129826558/1068607765` | Preload and earned-reward callback configured |
| App Open | `ca-app-pub-2409245129826558/6951102792` | ID supplied; app-open format is not integrated |

Current ad-flow safeguards:
- Interstitial requests use a 90-second cooldown and continue gameplay if an ad is not ready.
- Reward grants are tied to the rewarded-ad earned-reward callback.
- Rewarded ads do not grant rewards when an ad is unavailable.
- The current banner is created in the game activity; confirm the intended screen coverage on a physical device.
- Do not click your own live ads. Use Google test ads or registered test devices while testing.

Before public release, complete the AdMob privacy/consent message configuration and UMP consent integration, publish and verify the developer-site `app-ads.txt`, verify live inventory in AdMob, and complete Google Play's Data safety, ads, target-audience, and content declarations. Ad serving and revenue are subject to Google's review, policy compliance, traffic quality, fill and advertiser demand.

## Website and policy files
- GitHub Pages site source: [docs/](docs/)
- Privacy policy source: [docs/privacy-policy.html](docs/privacy-policy.html)
- Project-site copy of ads declaration: [docs/app-ads.txt](docs/app-ads.txt)
- Repository-root ads declaration: [app-ads.txt](app-ads.txt)

The repository's project Pages URL (if Pages is enabled) is a project path. AdMob's `app-ads.txt` must be served at the root of the developer website domain, not merely from a GitHub repository's blob page or a project subpath. A GitHub user-site repository named `ghostworkr.github.io` or a custom developer domain is required for the root URL.

## Android build

Build locally:
```bash
./gradlew assembleDebug
./gradlew bundleDebug
```

GitHub Actions builds debug APK and AAB artifacts on pushes to `main`. These are debug builds for testing, not Play Store release artifacts. A Play Store release requires a release-signed AAB and a securely managed upload keystore.

## Credits and license
CUBE RUSH is a rebranded derivative of [Cube Run by Eve-146T](https://github.com/Eve-146T/cube-run), built with libGDX. This derivative retains the **GNU General Public License v3.0**. See [LICENSE](LICENSE) and preserve the original copyright and license notices when redistributing.
