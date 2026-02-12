# Fix PowerShell Execution Policy for npm

## Quick Fix (Recommended)

Run PowerShell **as Administrator** and execute:

```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

Then verify:
```powershell
npm --version
```

## Alternative Solutions

### Option 1: Set for Current User Only (Safest)

```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

### Option 2: Set for Current Process Only (Temporary)

```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope Process
```

This only works for the current PowerShell session.

### Option 3: Bypass for Single Command

```powershell
powershell -ExecutionPolicy Bypass -Command "npm --version"
```

## Step-by-Step Instructions

### Method 1: Using Administrator PowerShell

1. **Open PowerShell as Administrator:**
   - Press `Windows Key + X`
   - Select "Windows PowerShell (Admin)" or "Terminal (Admin)"
   - Click "Yes" when prompted by UAC

2. **Run the command:**
   ```powershell
   Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
   ```

3. **Type `Y` and press Enter** when prompted

4. **Verify it works:**
   ```powershell
   npm --version
   ```

### Method 2: Check Current Policy

First, check your current execution policy:

```powershell
Get-ExecutionPolicy -List
```

You'll see something like:
```
        Scope ExecutionPolicy
        ----- ---------------
MachinePolicy       Undefined
   UserPolicy       Undefined
      Process       Undefined
  CurrentUser       Restricted
 LocalMachine       Undefined
```

### Method 3: Use Command Prompt Instead

If you prefer, you can use Command Prompt (cmd.exe) instead of PowerShell:

1. Open Command Prompt (cmd.exe)
2. Run:
   ```cmd
   npm --version
   ```

Command Prompt doesn't have execution policy restrictions.

## Understanding Execution Policies

- **Restricted**: No scripts can run (your current setting)
- **RemoteSigned**: Local scripts can run, downloaded scripts need to be signed
- **Unrestricted**: All scripts can run (less secure)
- **Bypass**: No restrictions (not recommended)

**RemoteSigned** is the recommended setting - it allows local scripts (like npm) to run while still protecting against malicious downloaded scripts.

## After Fixing

Once the execution policy is set, you can proceed with:

```powershell
cd C:\Users\Perennial\generated\LicenceManagementSystem\frontend
npm install
npm run dev
```

## Troubleshooting

### If you get "Access Denied"

- Make sure you're running PowerShell as Administrator
- Try the CurrentUser scope instead of LocalMachine

### If it still doesn't work

1. Check if npm is in your PATH:
   ```powershell
   $env:Path -split ';' | Select-String nodejs
   ```

2. Try using Command Prompt instead:
   - Press `Win + R`
   - Type `cmd` and press Enter
   - Run `npm --version`

### Alternative: Use Command Prompt

If you continue having issues with PowerShell, you can use Command Prompt (cmd.exe) which doesn't have execution policy restrictions:

```cmd
cd C:\Users\Perennial\generated\LicenceManagementSystem\frontend
npm install
npm run dev
```
