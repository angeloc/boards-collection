# Buildroot/Yocto boards collection

A collection of boards that Buildroot and Yocto do not support yet. The repository
is both a Buildroot br2-external tree and a Yocto layer, `meta-boards`, and the two
share the board files in `board/`:

| Board                 | Defconfig               | brkas project                         | Yocto machine         |
|-----------------------|-------------------------|---------------------------------------|-----------------------|
| Industio Purple Pi R1 | `industio_purple_pi_r1` | `brkas-files/purple-pi-r1.yml`        | `purple-pi-r1`        |
| Luckfox Pico Mini A   | `luckfox_pico_mini_a`   | `brkas-files/luckfox-pico-mini-a.yml` | `luckfox-pico-mini-a` |
| Luckfox Pico Mini B   | `luckfox_pico_mini_b`   | `brkas-files/luckfox-pico-mini-b.yml` | `luckfox-pico-mini-b` |

The readme.txt in each board directory explains how to flash and boot it.

## The boards

### Industio Purple Pi R1

A small board with two Ethernet ports, marked IDO-SBC2D06-V2A.

- SoC: SigmaStar SSD202D, two Cortex-A7 cores, 128 MB DDR3 in the package.
- Storage: 256 MB SPI NAND and a microSD card slot.
- Network: two Ethernet ports and a SigmaStar SSW101B 2.4 GHz Wi-Fi chip on USB.
- Console: the USB to serial port of the board, 115200 8N1.
- Boot: the vendor IPL starts the U-Boot SPL and U-Boot from the SPI NAND. U-Boot boots
  the kernel FIT image of the `boot` partition, and the root filesystem is UBIFS.
- Flashing: `flash.sh` writes the boot loaders through the ISP port of the SoC with a
  CH341A adapter and microsnander, then the kernel and the root filesystem through
  U-Boot over the network.
- Software: Linux 7.3 with the SSD202D drivers of Daniel Palmer that are not merged yet,
  and U-Boot with the SSD202D support on top of mainline. Both come from the
  `industio-purple-pi-r1` branch of [angeloc/linux](https://github.com/angeloc/linux)
  and [angeloc/u-boot](https://github.com/angeloc/u-boot). The Wi-Fi driver is
  [angeloc/ssw101b](https://github.com/angeloc/ssw101b).

Links: [Industio](https://github.com/industio/PurPle-Pi-R1),
[linux-chenxing](https://linux-chenxing.org/infinity2/ido-sbc2d06/).

### Luckfox Pico Mini A and B

Two tiny boards with the same layout. The Pico Mini B adds an SPI NAND.

- SoC: Rockchip RV1103, one Cortex-A7 core, 64 MB DDR2 in the package.
- Storage: a microSD card slot. The Pico Mini B adds a 128 MB SPI NAND.
- Console: UART2 (`ttyS2` in Linux), 115200 8N1.
- Boot: the BootROM loads the idbloader (DDR init and U-Boot SPL) from the SPI NAND, else
  from the microSD card, else it waits in USB download (maskrom) mode.
  - Pico Mini A: everything is on the microSD card. U-Boot boots the ext4 root partition
    with `extlinux.conf`.
  - Pico Mini B: everything is on the SPI NAND. U-Boot boots the kernel FIT image of the
    `boot` partition, and the root filesystem is UBIFS.
- Flashing: a `dd` of the SD card image for the Pico Mini A. For the Pico Mini B,
  `flash-spinand.sh` writes the SPI NAND over USB in maskrom mode, with rkdeveloptool and
  the USB loader made from rkbin.
- Software: Linux 7.3 with the RV1103/RV1106 series of Simon Glass and Vladislav Leonov
  that are still under review, and U-Boot 2026.10 with the RV1103 series of Simon Glass.
  Both come from the `luckfox-pico-mini` branch of
  [angeloc/linux](https://github.com/angeloc/linux) and
  [angeloc/u-boot](https://github.com/angeloc/u-boot). The DDR initialization blob comes
  from [rkbin](https://github.com/rockchip-linux/rkbin).

Link: [Luckfox wiki](https://wiki.luckfox.com/Luckfox-Pico-Plus-Mini/).

## Build with brkas

[brkas](https://github.com/angeloc/brkas) fetches Buildroot, applies the patches in
`patches/buildroot` and builds the board. Run it from the top of this repository:

    $ brkas build brkas-files/purple-pi-r1.yml

The images are in `build/purple-pi-r1/images`. `brkas-container` builds the same way
inside a container.

## Build with plain Buildroot

Use the Buildroot commit pinned in `brkas-files/common.yml` and apply the patches in
`patches/buildroot` to it first. Then:

    $ make BR2_EXTERNAL=/path/to/this/repository industio_purple_pi_r1_defconfig
    $ make

## Build with Yocto

The layer is for wrynose and needs only openembedded-core. The kas files in `kas-files/`
build `boards-image`, a small console system like the Buildroot one, with the `boards`
distro of the layer: busybox with its init and mdev, and wpa_supplicant on the boards with
Wi-Fi. Run kas from the top of this repository, with a work directory of its
own:

    $ mkdir -p build-yocto
    $ KAS_WORK_DIR=$PWD/build-yocto kas-container build kas-files/purple-pi-r1.yml

The images are in `build-yocto/build/tmp/deploy/images/purple-pi-r1`, with the names
the flash scripts use, as in Buildroot (`rootfs.ubi`, `kernel.fit`, `boot.itb`,
`u-boot.img`, `ipl`, `idbloader.img`). The SD card image of the Pico Mini A is
`rootfs.wic`.
