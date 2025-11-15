# No Predict

**Version:** 1.0.0  
**Author:** Nim  
**License:** All Rights Reserved

A Fabric mod for Minecraft that prevents client-side prediction issues with tripwire blocks and tripwire hooks, specifically designed to fix problems on servers using plugins like CraftEngine that utilize retextured tripwire states to display custom blocks.

## What Does This Mod Do?

No Predict is a client-side mod that eliminates visual desynchronization and prediction errors related to tripwire mechanics in Minecraft. It prevents the client from predicting the behavior of tripwire blocks and tripwire hooks before the server confirms the action.

**Primary Use Case**: This mod is specifically designed to fix visual glitches on servers that use plugins like **CraftEngine** which repurpose tripwire block states to display custom blocks. When these servers send custom block data using tripwire states, Minecraft's client-side prediction system can cause these blocks to flicker, disappear, or behave erratically. No Predict prevents these issues by disabling prediction for tripwire-related blocks.

### Key Features

- **Prevents Tripwire Break Prediction**: Stops the client from visually breaking tripwire blocks and tripwire hooks until the server confirms the action
- **Prevents Tripwire Hook Attachment Prediction**: Blocks client-side prediction of tripwire hooks attaching to neighboring blocks
- **Eliminates Visual Desync**: Removes the annoying "ghost" effects where blocks appear to break or connect but then snap back to their original state
- **Client-Side Only**: Works entirely on the client without requiring server installation

## Why Is This Needed?

Minecraft's client-side prediction system is designed to make the game feel more responsive by showing actions immediately. However, with certain blocks like tripwires, this can lead to:

1. **Visual Glitches**: You break a tripwire, it disappears, then suddenly reappears a moment later
2. **Confusing Gameplay**: Tripwire hooks appear to connect to blocks, but the connection doesn't actually happen
3. **Redstone Timing Issues**: Prediction can interfere with precise redstone contraptions using tripwires

No Predict solves these issues by forcing the client to wait for server confirmation before updating the visual state of tripwire-related blocks.

## Technical Details

The mod uses Fabric's Mixin system to intercept specific methods:

- **ClientPlayerInteractionManagerMixin**: Cancels the `breakBlock` method when targeting `TripwireBlock` or `TripwireHookBlock` instances on the client side
- **TripwireHookBlockMixin**: Intercepts the `getStateForNeighborUpdate` method to prevent attachment prediction on the client

All changes are logged to the console for debugging purposes, showing when predictions are prevented.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for your Minecraft version
2. Download the No Predict mod JAR file
3. Place the JAR in your `mods` folder
4. Launch Minecraft with Fabric

## Requirements

- Minecraft 1.21.8
- Fabric Loader 0.18.0 or higher
- Fabric API 0.136.0+1.21.8 or higher

## Compatibility

- **Client-Side Only**: This mod only needs to be installed on the client
- **Server Compatibility**: Works on all servers (vanilla, Spigot, Paper, etc.) without requiring server-side installation
- **Mod Compatibility**: Should be compatible with most other mods that don't heavily modify tripwire behavior

## Configuration

No Predict currently has no configuration options. The mod operates automatically when installed.

## Building from Source

```bash
# Clone the repository
git clone <repository-url>
cd no-predict

# Build the mod
./gradlew build

# The built JAR will be in build/libs/
```

## License

This mod is distributed under an All Rights Reserved license. See LICENSE.txt for details.

## Support

For issues, questions, or suggestions, please refer to the project's issue tracker.