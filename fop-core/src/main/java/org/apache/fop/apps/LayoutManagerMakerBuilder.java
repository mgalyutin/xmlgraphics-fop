package org.apache.fop.apps;

import org.apache.fop.layoutmgr.LayoutManagerMaker;

public interface LayoutManagerMakerBuilder {

    LayoutManagerMaker create(FOUserAgent userAgent);

}
