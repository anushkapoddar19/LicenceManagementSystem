# Node.js Installation Guide for Windows

## Step 1: Download Node.js

1. Go to the official Node.js website: https://nodejs.org/
2. Download the **LTS (Long Term Support)** version (recommended)
   - Look for the version labeled "LTS" - currently v20.x or v18.x
   - Choose the Windows Installer (.msi) for your system:
     - **64-bit**: Windows x64 Installer
     - **32-bit**: Windows x86 Installer (if you have a 32-bit system)

## Step 2: Install Node.js

1. Run the downloaded `.msi` installer
2. Follow the installation wizard:
   - Click "Next" on the welcome screen
   - Accept the license agreement
   - Choose installation location (default is fine)
   - **Important**: Make sure "Add to PATH" is checked (it should be by default)
   - Click "Install"
   - Wait for installation to complete
   - Click "Finish"

## Step 3: Verify Installation

Open a **new** PowerShell or Command Prompt window and run:

```powershell
node --version
npm --version
```

You should see version numbers like:
```
v20.10.0
10.2.3
```

## Step 4: Install Frontend Dependencies

Once Node.js is installed, navigate to the frontend directory and install:

```powershell
cd C:\Users\Perennial\generated\LicenceManagementSystem\frontend
npm install
```

## Alternative: Using Chocolatey (if you have it)

If you have Chocolatey package manager installed:

```powershell
choco install nodejs-lts
```

## Alternative: Using Winget (Windows Package Manager)

If you have Windows 10/11 with winget:

```powershell
winget install OpenJS.NodeJS.LTS
```

## Troubleshooting

### Issue: "npm is not recognized" after installation

**Solution:**
1. Close and reopen your PowerShell/Command Prompt
2. If still not working, restart your computer
3. Verify PATH: Check if Node.js is in your system PATH:
   - Search for "Environment Variables" in Windows
   - Check "Path" variable includes Node.js installation directory
   - Usually: `C:\Program Files\nodejs\`

### Issue: Permission errors

**Solution:**
Run PowerShell as Administrator:
1. Right-click PowerShell
2. Select "Run as Administrator"
3. Try the command again

### Issue: Installation fails

**Solution:**
1. Make sure you have administrator privileges
2. Disable antivirus temporarily (if needed)
3. Try downloading the installer again
4. Check Windows Event Viewer for specific errors

## Quick Verification Commands

After installation, verify everything works:

```powershell
# Check Node.js version
node --version

# Check npm version
npm --version

# Check npm configuration
npm config list

# Test npm by installing a global package (optional)
npm install -g npm@latest
```

## Next Steps

Once Node.js is installed:

1. **Install frontend dependencies:**
   ```powershell
   cd frontend
   npm install
   ```

2. **Start development server:**
   ```powershell
   npm run dev
   ```

3. **Open browser:**
   Navigate to `http://localhost:3000`

## System Requirements

- **Windows**: Windows 10 or later (64-bit recommended)
- **RAM**: At least 4GB (8GB recommended)
- **Disk Space**: ~500MB for Node.js + dependencies

## Recommended Node.js Version

- **LTS Version**: v20.x or v18.x (Long Term Support)
- These versions are stable and well-supported

## Need Help?

If you encounter issues:
1. Check Node.js documentation: https://nodejs.org/en/docs/
2. Check npm documentation: https://docs.npmjs.com/
3. Verify installation: `node --version` and `npm --version`
