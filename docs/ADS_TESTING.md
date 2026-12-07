# CUBE RUSH ad integration test notes

This project currently uses Google's official GMA Next-Gen sample app ID and test ad-unit IDs only.

## Placement map

- Adaptive banner: the Activity root hosts the banner above all app UI, covering the main menu, active gameplay, and level/section selection screens.
- Interstitial: player-triggered pause, game-over results, restarting into another run, and exiting from the main menu. A shared 90-second cooldown avoids back-to-back full-screen interruptions.
- Rewarded free coins: main-menu button grants 250 coins only from the SDK earned-reward callback.
- Rewarded double coins: results screen button grants a bonus equal to the run's coins, which are already banked during play; the button can only pay once per results screen.
- Rewarded revive: results screen button grants one capped revive stock and starts a fresh run. That stock protects the next run; it does not rewind the just-finished run.
- If no rewarded ad is ready, the game grants nothing and allows the player to retry.

## Before production

1. Register CUBE RUSH in AdMob and replace the sample App ID and every test ad-unit ID with the app's own IDs.
2. Implement the applicable consent flow and privacy disclosures; publish an accurate privacy policy and complete Play Console Data safety / ads declarations.
3. Keep test IDs in development builds. Never click live ads while testing.
4. Verify banner safe-area placement and every reward flow on physical Android devices before release.

The current test IDs do not generate publisher revenue.
