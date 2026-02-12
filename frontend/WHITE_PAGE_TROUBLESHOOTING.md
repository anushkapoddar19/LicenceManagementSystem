# White Page Troubleshooting

## Quick Fixes

### 1. Check Browser Console
**Most Important Step!**

1. Open browser Developer Tools (Press **F12**)
2. Go to **"Console"** tab
3. Look for **red error messages**
4. **Copy the error message** and share it

Common errors you might see:
- `Cannot find module...`
- `Unexpected token...`
- `ReferenceError: ... is not defined`
- `TypeError: ...`

### 2. Check Terminal/Console
Look at the terminal where you ran `npm run dev`:
- Are there any **compilation errors**?
- Does it show "ready" or errors?
- Check for TypeScript errors

### 3. Clear Browser Cache
1. Press **Ctrl + Shift + Delete**
2. Select "Cached images and files"
3. Clear data
4. Refresh page (Ctrl + F5)

### 4. Clear localStorage
1. Open DevTools (F12)
2. Go to **Application** tab
3. Click **Local Storage** → `http://localhost:3000`
4. Right-click → **Clear**
5. Refresh page

### 5. Restart Dev Server
1. Stop the dev server (Ctrl + C in terminal)
2. Delete `node_modules/.vite` folder (if exists)
3. Restart:
   ```powershell
   cd frontend
   npm run dev
   ```

### 6. Check Network Tab
1. Open DevTools (F12)
2. Go to **Network** tab
3. Refresh page
4. Check if `main.tsx` or `App.tsx` loads
5. Look for failed requests (red)

## Common Issues

### Issue: "Cannot find module 'zustand/middleware'"
**Solution:**
```powershell
cd frontend
npm install zustand
```

### Issue: "Cannot find module 'react-query'"
**Solution:**
```powershell
cd frontend
npm install react-query
```

### Issue: TypeScript errors
**Solution:**
Check terminal for TypeScript compilation errors and fix them.

### Issue: Port already in use
**Solution:**
```powershell
# Kill process on port 3000
netstat -ano | findstr :3000
taskkill /PID <PID> /F
```

## Debug Steps

1. **Check if root element exists:**
   - Open DevTools → Elements tab
   - Look for `<div id="root"></div>`
   - It should be there

2. **Check if JavaScript is loading:**
   - Network tab → Look for `main.tsx`
   - Should show status 200

3. **Check for React errors:**
   - Console tab → Filter by "Error"
   - Look for React-related errors

4. **Try minimal test:**
   - Temporarily replace App.tsx content with:
   ```tsx
   export default function App() {
     return <div>Hello World</div>
   }
   ```
   - If this works, the issue is in App.tsx or imports

## Still Not Working?

Share:
1. **Browser console errors** (F12 → Console)
2. **Terminal output** from `npm run dev`
3. **Network tab** - any failed requests?
4. **Browser name and version**
