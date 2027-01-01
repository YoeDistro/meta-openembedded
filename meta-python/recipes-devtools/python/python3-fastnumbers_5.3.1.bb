SUMMARY = "Super-fast and clean conversions to numbers."
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=8e9d9b514e28767edbfab2c472f69f31"


SRC_URI += "file://0001-parser-avoid-undefined-double-to-long-conversion-in-.patch"
SRC_URI[sha256sum] = "9685565bb0662cfe7b02254eb11da661cf7df68a12c69583a643821cb8bdf902"

inherit pypi python_setuptools_build_meta ptest-python-pytest

DEPENDS += "python3-setuptools-scm-native"

RDEPENDS:${PN}-ptest += "\
						 python3-ctypes \
						 python3-hypothesis \
						 python3-numpy \
						 python3-typing-extensions \
						 "
