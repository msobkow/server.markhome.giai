// Description: Java 25 JavaFX Display Element Factory for ISOCcy.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.securejavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/**
 *	SecureJavaFXISOCcyFactory JavaFX Display Element Factory
 *	for ISOCcy.
 */
public class SecureJavaFXISOCcyFactory
implements ISecureJavaFXISOCcyFactory
{
	protected ISecureJavaFXSchema javafxSchema = null;

	public SecureJavaFXISOCcyFactory( ISecureJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, ISecureISOCcyObj argFocus ) {
		SecureJavaFXISOCcyAttrPane retnew = new SecureJavaFXISOCcyAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		ICFLibAnyObj argContainer,
		ISecureISOCcyObj argFocus,
		Collection<ISecureISOCcyObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		SecureJavaFXISOCcyListPane retnew = new SecureJavaFXISOCcyListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		ISecureISOCcyObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<ISecureISOCcyObj> argDataCollection,
		ISecureJavaFXISOCcyChosen whenChosen )
	{
		SecureJavaFXISOCcyPickerPane retnew = new SecureJavaFXISOCcyPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, ISecureISOCcyObj argFocus ) {
		SecureJavaFXISOCcyEltTabPane retnew = new SecureJavaFXISOCcyEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, ISecureISOCcyObj argFocus ) {
		SecureJavaFXISOCcyAddPane retnew = new SecureJavaFXISOCcyAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, ISecureISOCcyObj argFocus ) {
		SecureJavaFXISOCcyViewEditPane retnew = new SecureJavaFXISOCcyViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, ISecureISOCcyObj argFocus, ICFDeleteCallback callback ) {
		SecureJavaFXISOCcyAskDeleteForm retnew = new SecureJavaFXISOCcyAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newFinderForm( ICFFormManager formManager ) {
		SecureJavaFXISOCcyFinderForm retnew = new SecureJavaFXISOCcyFinderForm( formManager, javafxSchema );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		ISecureISOCcyObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<ISecureISOCcyObj> argDataCollection,
		ISecureJavaFXISOCcyChosen whenChosen )
	{
		SecureJavaFXISOCcyPickerForm retnew = new SecureJavaFXISOCcyPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, ISecureISOCcyObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		SecureJavaFXISOCcyAddForm retnew = new SecureJavaFXISOCcyAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, ISecureISOCcyObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		SecureJavaFXISOCcyViewEditForm retnew = new SecureJavaFXISOCcyViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
