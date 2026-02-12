# Clear Vite Cache - Fix White Page

## Quick Fix Steps

### Step 1: Stop Dev Server
Press **Ctrl + C** in the terminal where `npm run dev` is running

### Step 2: Clear Vite Cache
```powershell
cd C:\Users\Perennial\generated\LicenceManagementSystem\frontend
Remove-Item -Recurse -Force node_modules\.vite -ErrorAction SilentlyContinue
```

Or manually delete:
- Go to `frontend/node_modules/.vite` folder
- Delete it if it exists

### Step 3: Restart Dev Server
```powershell
npm run dev
```

### Step 4: Hard Refresh Browser
- Press **Ctrl + Shift + R** (or Ctrl + F5)
- Or clear browser cache

## Alternative: Full Clean

If the above doesn't work:

```powershell
cd C:\Users\Perennial\generated\LicenceManagementSystem\frontend

# Delete cache and node_modules
Remove-Item -Recurse -Force node_modules\.vite -ErrorAction SilentlyContinue
Remove-Item -Recurse -Force dist -ErrorAction SilentlyContinue

# Reinstall (optional, only if needed)
# Remove-Item -Recurse -Force node_modules
# npm install

# Restart
npm run dev
```
