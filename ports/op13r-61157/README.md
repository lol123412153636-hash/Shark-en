# OnePlus 13R (CPH2691) — 6.1.157

- **Device:** CPH2691 (OnePlus 13R)
- **System:** ColorOS 17 / `CPH2691_17.0.0.105`
- **Kernel:** `6.1.157-android14-11-o-gaf313efe1149`
- **Status:** Verified 3/3, stable (already listed in the main supported-devices table)

## FinaSU support

FinaSU is now selectable for the CVE61157 family in the app. The LKM is built
with `lkm/build-finasu.sh` against the 6.1.157 GKI source.

### Build

```bash
# Inside the DDK container, with the 6.1.157 GKI source mounted at
# /work/kdir/android14-6.1.157:
bash lkm/build-finasu.sh
