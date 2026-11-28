SUMMARY = "bootfiles for rpi4"
DESCRIPTION = "Receipt for bootfiles for rpi4"
LICENSE = "Broadcom-RPi"
LIC_FILES_CHKSUM = "file://LICENCE.broadcom;md5=c403841ff2837657b2ed8e5bb474ac8d"


PV = "1.20260915"

SRC_URI = "https://github.com/raspberrypi/firmware/archive/refs/tags/${PV}.tar.gz \
           file://config.txt \
           file://cmdline.txt \
           file://extlinux.conf"

SRC_URI[sha256sum] = "58751354e5c8289d3660511958e8c7869de010f6719d8e1859820391058a337c"

S = "${WORKDIR}/firmware-${PV}/boot"

inherit deploy

do_deploy() {
	install -m 644 ${S}/start4.elf	 ${DEPLOYDIR}
    install -m 644 ${S}/fixup4.dat	 ${DEPLOYDIR}
#    install -m 644 ${S}/bcm2711-rpi-4-b.dtb	 ${DEPLOYDIR}
    install -m 644 ${WORKDIR}/cmdline.txt	 ${DEPLOYDIR}
    install -m 644 ${WORKDIR}/config.txt	 ${DEPLOYDIR}
    install -m 644 ${WORKDIR}/extlinux.conf	 ${DEPLOYDIR}
}

addtask deploy after do_install

#start4.elf	Tak
#fixup4.dat	Tak
#config.txt	Tak
#cmdline.txt	Tak
# kernel8.img	w linux-rpi4	Nie
# bcm2711-rpi-4-b.dtb	Tak
# overlays/*.dtbo	Nie wiem
# bootcode.bin	Nie wiem
# kernel7l.img	Nie
# modules/	Nie wiem

#TODO: Sprawdzic komendami bitbake machine, workdir dla bootfiles, virtual kernel itd
