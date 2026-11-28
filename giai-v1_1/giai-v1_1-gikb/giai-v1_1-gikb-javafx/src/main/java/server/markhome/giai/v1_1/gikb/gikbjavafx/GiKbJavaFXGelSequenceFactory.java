// Description: Java 25 JavaFX Display Element Factory for GelSequence.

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
 *	GiKbJavaFXGelSequenceFactory JavaFX Display Element Factory
 *	for GelSequence.
 */
public class GiKbJavaFXGelSequenceFactory
implements IGiKbJavaFXGelSequenceFactory
{
	protected IGiKbJavaFXSchema javafxSchema = null;

	public GiKbJavaFXGelSequenceFactory( IGiKbJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IGiKbGelSequenceObj argFocus ) {
		GiKbJavaFXGelSequenceAttrPane retnew = new GiKbJavaFXGelSequenceAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IGiKbGelCacheObj argContainer,
		IGiKbGelSequenceObj argFocus,
		Collection<IGiKbGelSequenceObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		GiKbJavaFXGelSequenceListPane retnew = new GiKbJavaFXGelSequenceListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IGiKbGelSequenceObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelSequenceObj> argDataCollection,
		IGiKbJavaFXGelSequenceChosen whenChosen )
	{
		GiKbJavaFXGelSequencePickerPane retnew = new GiKbJavaFXGelSequencePickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IGiKbGelSequenceObj argFocus ) {
		GiKbJavaFXGelSequenceEltTabPane retnew = new GiKbJavaFXGelSequenceEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IGiKbGelSequenceObj argFocus ) {
		GiKbJavaFXGelSequenceAddPane retnew = new GiKbJavaFXGelSequenceAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IGiKbGelSequenceObj argFocus ) {
		GiKbJavaFXGelSequenceViewEditPane retnew = new GiKbJavaFXGelSequenceViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IGiKbGelSequenceObj argFocus, ICFDeleteCallback callback ) {
		GiKbJavaFXGelSequenceAskDeleteForm retnew = new GiKbJavaFXGelSequenceAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IGiKbGelSequenceObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelSequenceObj> argDataCollection,
		IGiKbJavaFXGelSequenceChosen whenChosen )
	{
		GiKbJavaFXGelSequencePickerForm retnew = new GiKbJavaFXGelSequencePickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IGiKbGelSequenceObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		GiKbJavaFXGelSequenceAddForm retnew = new GiKbJavaFXGelSequenceAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IGiKbGelSequenceObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		GiKbJavaFXGelSequenceViewEditForm retnew = new GiKbJavaFXGelSequenceViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
