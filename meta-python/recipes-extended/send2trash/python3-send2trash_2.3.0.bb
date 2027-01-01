SUMMARY = "Send file to trash natively under Mac OS X, Windows and Linux"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=11da1005a52f79c8bf7ab895f305684f"

inherit pypi python_setuptools_build_meta ptest-python-pytest

SRC_URI += "file://run-ptest"
SRC_URI[sha256sum] = "2d18baa44d811e64800b0009de679c091e2bf376e1732ed55350b8dcbdfe84a1"

# some tests load backends from ../send2trash
do_install_ptest:append() {
    ln -s ${PYTHON_SITEPACKAGES_DIR}/send2trash ${D}${PTEST_PATH}/send2trash
}

RDEPENDS:${PN} += "\
    python3-io \
    python3-datetime \
"

RDEPENDS:${PN}-ptest += "python3-ctypes"
