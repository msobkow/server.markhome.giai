// Description: Java 25 JavaFX Element TabPane implementation for TableInfo.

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
import java.util.List;
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/**
 *	SecureJavaFXTableInfoEltTabPane JavaFX Element TabPane implementation
 *	for TableInfo.
 */
public class SecureJavaFXTableInfoEltTabPane
extends CFTabPane
implements ISecureJavaFXTableInfoPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected ISecureJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabChildrenSubRefsList = "Optional Children Subclass Table References";
	protected CFTab tabChildrenSubRefs = null;
	protected CFBorderPane tabViewChildrenSubRefsListPane = null;

	public SecureJavaFXTableInfoEltTabPane( ICFFormManager formManager, ISecureJavaFXSchema argSchema, ISecureTableInfoObj argFocus ) {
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
		// argFocus is optional; focus may be set later during execution as
		// conditions of the runtime change.
		javafxSchema = argSchema;
		setJavaFXFocusAsTableInfo( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabChildrenSubRefs = new CFTab();
		tabChildrenSubRefs.setText( LABEL_TabChildrenSubRefsList );
		tabChildrenSubRefs.setContent( getTabViewChildrenSubRefsListPane() );
		getTabs().add( tabChildrenSubRefs );
		javafxIsInitializing = false;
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

	public ISecureJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof ISecureTableInfoObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"ISecureTableInfoObj" );
		}
	}

	public void setJavaFXFocusAsTableInfo( ISecureTableInfoObj value ) {
		setJavaFXFocus( value );
	}

	public ISecureTableInfoObj getJavaFXFocusAsTableInfo() {
		return( (ISecureTableInfoObj)getJavaFXFocus() );
	}

	protected class RefreshChildrenSubRefsList
	implements ICFRefreshCallback
	{
		public RefreshChildrenSubRefsList() {
		}

		public void refreshMe() {
			Collection<ISecureTableInfoObj> dataCollection;
			ISecureTableInfoObj focus = (ISecureTableInfoObj)getJavaFXFocusAsTableInfo();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenSubRefs( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenSubRefsListPane();
			ISecureJavaFXTableInfoPaneList jpList = (ISecureJavaFXTableInfoPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenSubRefsListPane() {
		if( tabViewChildrenSubRefsListPane == null ) {
			ISecureTableInfoObj focus = (ISecureTableInfoObj)getJavaFXFocusAsTableInfo();
			ICFLibAnyObj javafxContainer;
			javafxContainer = null;
			tabViewChildrenSubRefsListPane = javafxSchema.getTableInfoFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenSubRefsList(), false );
		}
		return( tabViewChildrenSubRefsListPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
		if( tabViewChildrenSubRefsListPane != null ) {
			((ISecureJavaFXTableInfoPaneCommon)tabViewChildrenSubRefsListPane).setPaneMode( value );
		}
	}
}
