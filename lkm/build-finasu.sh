#!/bin/bash
set -e

export ARCH=arm64
CROSS_COMPILE=aarch64-linux-gnu-

# OnePlus 13R (CPH2691) kernel 6.1.157
# Adjust this path to your local 6.1.157 GKI source tree.
KDIR=/work/kdir/android14-6.1.157

cd /work/finasu/kernel

make -C "$KDIR" M="$PWD" MO="$PWD" CONFIG_KSU=m CC=clang modules -j"$(nproc)" \
  > /out/finasu-build.log 2>&1 || {
    tail -30 /out/finasu-build.log
    exit 1
  }

tail -5 /out/finasu-build.log
cp kernelsu.ko /out/finasu-kernelsu.ko
llvm-strip -d /out/finasu-kernelsu.ko || true
strings -a /out/finasu-kernelsu.ko | grep -m1 'vermagic='
ls -l /out/finasu-kernelsu.ko
