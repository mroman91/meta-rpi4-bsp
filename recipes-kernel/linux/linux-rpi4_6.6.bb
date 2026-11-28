SUMMARY = "Linux kernel for Raspberry Pi 4"
DESCRIPTION = "Linux kernel with board-specific configuration for Raspberry Pi 4"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

inherit kernel kernel-yocto

LINUX_VERSION = "6.6.63"
PV = "${LINUX_VERSION}+git"

SRC_URI = "git://github.com/raspberrypi/linux.git;protocol=https;branch=rpi-6.6.y"
SRCREV = "e442e5c1ab6bff5b5460b4fc949beb72aaf77970"

S = "${WORKDIR}/git"

KBUILD_DEFCONFIG = "bcm2711_defconfig"
KCONFIG_MODE = "--alldefconfig"
