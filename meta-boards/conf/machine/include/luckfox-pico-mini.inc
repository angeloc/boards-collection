# Luckfox Pico Mini: Rockchip RV1103, 64 MiB DDR

require conf/machine/include/arm/armv7a/tune-cortexa7.inc
DEFAULTTUNE = "cortexa7thf-neon-vfpv4"

SERIAL_CONSOLES = "115200;ttyS2"

PREFERRED_PROVIDER_virtual/kernel = "linux-luckfox-pico-mini"
KERNEL_IMAGETYPE = "zImage"

PREFERRED_PROVIDER_virtual/bootloader = "u-boot-luckfox-pico-mini"
RKBIN_TPL = "bin/rv11/rv1106_ddr_924MHz_v1.15.bin"

EXTRA_IMAGEDEPENDS += "virtual/bootloader"
