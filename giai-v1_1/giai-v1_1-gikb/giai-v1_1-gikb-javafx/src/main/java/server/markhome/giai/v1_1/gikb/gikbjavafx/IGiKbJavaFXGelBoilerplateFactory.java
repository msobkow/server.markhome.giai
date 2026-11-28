// Description: Java 25 JavaFX Display Element Factory Interface for GelBoilerplate.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbjavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	IGiKbJavaFXGelBoilerplateFactory JavaFX Display Element Factory Interface
 *	for GelBoilerplate.
 */
public interface IGiKbJavaFXGelBoilerplateFactory
{
	public CFGridPane newAttrPane( ICFFormManager formManager, IGiKbGelBoilerplateObj javaFXFocus );

	public CFBorderPane newListPane( ICFFormManager formManager,
		IGiKbGelCacheObj argContainer,
		IGiKbGelBoilerplateObj argFocus,
		Collection<IGiKbGelBoilerplateObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain );

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IGiKbGelBoilerplateObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelBoilerplateObj> argDataCollection,
		IGiKbJavaFXGelBoilerplateChosen whenChosen );

	public CFTabPane newEltTabPane( ICFFormManager formManger, IGiKbGelBoilerplateObj javaFXFocus );

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IGiKbGelBoilerplateObj javaFXFocus, ICFDeleteCallback callback );

	public CFSplitPane newAddPane( ICFFormManager formManger, IGiKbGelBoilerplateObj javaFXFocus );

	public CFSplitPane newViewEditPane( ICFFormManager formManger, IGiKbGelBoilerplateObj javaFXFocus );

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IGiKbGelBoilerplateObj javaFXFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelBoilerplateObj> argDataCollection,
		IGiKbJavaFXGelBoilerplateChosen whenChosen );

	public CFBorderPane newAddForm( ICFFormManager formManager, IGiKbGelBoilerplateObj javaFXFocus, ICFFormClosedCallback closeCallback, boolean allowSave );

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IGiKbGelBoilerplateObj javaFXFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd );
}
