SUMMARY = "Wi-Fi of the boards: wpa_supplicant and DHCP on wlan0 at boot"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

SRC_URI = "file://wifi"

S = "${UNPACKDIR}"

inherit allarch

do_install() {
	install -D -m 0755 ${S}/wifi ${D}${sysconfdir}/init.d/wifi
	install -d ${D}${sysconfdir}/rcS.d
	ln -s ../init.d/wifi ${D}${sysconfdir}/rcS.d/S41wifi
}

RDEPENDS:${PN} = "boards-init wpa-supplicant wireless-regdb-static"
