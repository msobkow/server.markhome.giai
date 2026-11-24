// Description: Java 25 JavaFX Picker Form implementation for SecTentGrpMemb.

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
 *	SecureJavaFXSecTentGrpMembPickerForm JavaFX Picker Form implementation
 *	for SecTentGrpMemb.
 */
public class SecureJavaFXSecTentGrpMembPickerForm
extends CFBorderPane
implements ISecureJavaFXSecTentGrpMembPaneList,
	ICFForm
{
	protected ICFFormManager cfFormManager = null;
	protected CFBorderPane javafxPickerPane = null;
	protected ISecureJavaFXSchema javafxSchema = null;
	protected Collection<ISecureSecTentGrpMembObj> javafxDataCollection = null;

	public SecureJavaFXSecTentGrpMembPickerForm( ICFFormManager formManager,
		ISecureJavaFXSchema argSchema,
		ISecureSecTentGrpMembObj argFocus,
		ISecureSecTentGrpObj argContainer,
		Collection<ISecureSecTentGrpMembObj> argDataCollection,
		ISecureJavaFXSecTentGrpMembChosen whenChosen )
	{
		super();
		final String S_ProcName = "construct-schema-focus";
		if( formManager == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"formManager" );
		}
		cfFormManager = formManager;
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				2,
				"argSchema" );
		}
		if( whenChosen == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				6,
				"whenChosen" );
		}
		// argFocus is optional; focus may be set later during execution as
		// conditions of the runtime change.
		javafxSchema = argSchema;
		javafxPickerPane = argSchema.getSecTentGrpMembFactory().newPickerPane( cfFormManager, argFocus, argContainer, argDataCollection, whenChosen );
		setJavaFXFocusAsSecTentGrpMemb( argFocus );
		setJavaFXDataCollection( argDataCollection );
		setJavaFXContainer( argContainer );
		setCenter( javafxPickerPane );
		setPaneMode( CFPane.PaneMode.View );
	}

	public ICFFormManager getCFFormManager() {
		return( cfFormManager );
	}

	public void setCFFormManager( ICFFormManager value ) {
		final String S_ProcName = "setCFFormManager";
		if( value == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"value" );
		}
		cfFormManager = value;
	}

	public void forceCancelAndClose() {
		if( cfFormManager != null ) {
			if( cfFormManager.getCurrentForm() == this ) {
				cfFormManager.closeCurrentForm();
			}
		}
	}

	public ISecureJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof ISecureSecTentGrpMembObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"ISecureSecTentGrpMembObj" );
		}
		((ISecureJavaFXSecTentGrpMembPaneCommon)javafxPickerPane).setJavaFXFocus( (ISecureSecTentGrpMembObj)value );
	}

	public ISecureSecTentGrpMembObj getJavaFXFocusAsSecTentGrpMemb() {
		return( (ISecureSecTentGrpMembObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsSecTentGrpMemb( ISecureSecTentGrpMembObj value ) {
		setJavaFXFocus( value );
	}

	public Collection<ISecureSecTentGrpMembObj> getJavaFXDataCollection() {
		ISecureJavaFXSecTentGrpMembPaneList jplPicker = (ISecureJavaFXSecTentGrpMembPaneList)javafxPickerPane;
		Collection<ISecureSecTentGrpMembObj> cltn = jplPicker.getJavaFXDataCollection();
		return( cltn );
	}

	public void setJavaFXDataCollection( Collection<ISecureSecTentGrpMembObj> value ) {
		ISecureJavaFXSecTentGrpMembPaneList jplPicker = (ISecureJavaFXSecTentGrpMembPaneList)javafxPickerPane;
		jplPicker.setJavaFXDataCollection( value );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		if( value != CFPane.PaneMode.View ) {
			throw IYCFUsageException.getService().getInstance( getClass(),
				S_ProcName,
				Inz.x("cflibjavafx.common.PickerFormModes"),
				Inz.s("cflibjavafx.common.PickerFormModes") );
		}
		super.setPaneMode( value );
		if( javafxPickerPane != null ) {
			ISecureJavaFXSecTentGrpMembPaneCommon jpanelCommon = (ISecureJavaFXSecTentGrpMembPaneCommon)javafxPickerPane;
			jpanelCommon.setPaneMode( value );
		}
	}

	public ISecureSecTentGrpObj getJavaFXContainer() {
		ISecureJavaFXSecTentGrpMembPaneList jplPicker = (ISecureJavaFXSecTentGrpMembPaneList)javafxPickerPane;
		ISecureSecTentGrpObj cnt = jplPicker.getJavaFXContainer();
		return( cnt );
	}

	public void setJavaFXContainer( ISecureSecTentGrpObj value ) {
		ISecureJavaFXSecTentGrpMembPaneList jplPicker = (ISecureJavaFXSecTentGrpMembPaneList)javafxPickerPane;
		jplPicker.setJavaFXContainer( value );
	}
}
