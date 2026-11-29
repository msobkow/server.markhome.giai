// Description: Java 25 JavaFX Element TabPane implementation for GenFile.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbjavafx;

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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	GiKbJavaFXGenFileEltTabPane JavaFX Element TabPane implementation
 *	for GenFile.
 */
public class GiKbJavaFXGenFileEltTabPane
extends CFTabPane
implements IGiKbJavaFXGenFilePaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabComponentsGelExecAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsGelExec = null;
	public final String LABEL_TabComponentsBodyGelAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsBodyGel = null;
	public final String LABEL_TabComponentsSrcBundleGelAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsSrcBundleGel = null;
	public final String LABEL_TabComponentsBasePackageGelAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsBasePackageGel = null;
	public final String LABEL_TabComponentsModuleNameGelAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsModuleNameGel = null;
	public final String LABEL_TabComponentsSubPackageGelAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsSubPackageGel = null;
	public final String LABEL_TabComponentsExpClassGelAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsExpClassGel = null;
	public final String LABEL_TabComponentsExpKeyNameGelAttr = "Optional Components ExpansionKeyNameGel";
	protected CFTab tabComponentsExpKeyNameGel = null;
	public final String LABEL_TabComponentsExpFileNameGelAttr = "Optional Components ExpFileNameGel";
	protected CFTab tabComponentsExpFileNameGel = null;
	protected ScrollPane tabViewComponentsGelExecAttrScrollPane = null;
	protected CFGridPane tabViewComponentsGelExecAttrPane = null;
	protected ScrollPane tabViewComponentsBodyGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsBodyGelAttrPane = null;
	protected ScrollPane tabViewComponentsSrcBundleGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsSrcBundleGelAttrPane = null;
	protected ScrollPane tabViewComponentsBasePackageGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsBasePackageGelAttrPane = null;
	protected ScrollPane tabViewComponentsModuleNameGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsModuleNameGelAttrPane = null;
	protected ScrollPane tabViewComponentsSubPackageGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsSubPackageGelAttrPane = null;
	protected ScrollPane tabViewComponentsExpClassGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsExpClassGelAttrPane = null;
	protected ScrollPane tabViewComponentsExpKeyNameGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsExpKeyNameGelAttrPane = null;
	protected ScrollPane tabViewComponentsExpFileNameGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsExpFileNameGelAttrPane = null;

	public GiKbJavaFXGenFileEltTabPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGenFileObj argFocus ) {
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
		setJavaFXFocusAsGenFile( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabComponentsGelExec = new CFTab();
		tabComponentsGelExec.setText( LABEL_TabComponentsGelExecAttr );
		tabComponentsGelExec.setContent( getTabViewComponentsGelExecAttrScrollPane() );
		getTabs().add( tabComponentsGelExec );
		tabComponentsBodyGel = new CFTab();
		tabComponentsBodyGel.setText( LABEL_TabComponentsBodyGelAttr );
		tabComponentsBodyGel.setContent( getTabViewComponentsBodyGelAttrScrollPane() );
		getTabs().add( tabComponentsBodyGel );
		tabComponentsSrcBundleGel = new CFTab();
		tabComponentsSrcBundleGel.setText( LABEL_TabComponentsSrcBundleGelAttr );
		tabComponentsSrcBundleGel.setContent( getTabViewComponentsSrcBundleGelAttrScrollPane() );
		getTabs().add( tabComponentsSrcBundleGel );
		tabComponentsBasePackageGel = new CFTab();
		tabComponentsBasePackageGel.setText( LABEL_TabComponentsBasePackageGelAttr );
		tabComponentsBasePackageGel.setContent( getTabViewComponentsBasePackageGelAttrScrollPane() );
		getTabs().add( tabComponentsBasePackageGel );
		tabComponentsModuleNameGel = new CFTab();
		tabComponentsModuleNameGel.setText( LABEL_TabComponentsModuleNameGelAttr );
		tabComponentsModuleNameGel.setContent( getTabViewComponentsModuleNameGelAttrScrollPane() );
		getTabs().add( tabComponentsModuleNameGel );
		tabComponentsSubPackageGel = new CFTab();
		tabComponentsSubPackageGel.setText( LABEL_TabComponentsSubPackageGelAttr );
		tabComponentsSubPackageGel.setContent( getTabViewComponentsSubPackageGelAttrScrollPane() );
		getTabs().add( tabComponentsSubPackageGel );
		tabComponentsExpClassGel = new CFTab();
		tabComponentsExpClassGel.setText( LABEL_TabComponentsExpClassGelAttr );
		tabComponentsExpClassGel.setContent( getTabViewComponentsExpClassGelAttrScrollPane() );
		getTabs().add( tabComponentsExpClassGel );
		tabComponentsExpKeyNameGel = new CFTab();
		tabComponentsExpKeyNameGel.setText( LABEL_TabComponentsExpKeyNameGelAttr );
		tabComponentsExpKeyNameGel.setContent( getTabViewComponentsExpKeyNameGelAttrScrollPane() );
		getTabs().add( tabComponentsExpKeyNameGel );
		tabComponentsExpFileNameGel = new CFTab();
		tabComponentsExpFileNameGel.setText( LABEL_TabComponentsExpFileNameGelAttr );
		tabComponentsExpFileNameGel.setContent( getTabViewComponentsExpFileNameGelAttrScrollPane() );
		getTabs().add( tabComponentsExpFileNameGel );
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

	public IGiKbJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IGiKbGenFileObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenFileObj" );
		}
	}

	public void setJavaFXFocusAsGenFile( IGiKbGenFileObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGenFileObj getJavaFXFocusAsGenFile() {
		return( (IGiKbGenFileObj)getJavaFXFocus() );
	}

	public ScrollPane getTabViewComponentsGelExecAttrScrollPane() {
		if( tabViewComponentsGelExecAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refGelExec =
				( focus != null )
					? focus.getOptionalComponentsGelExec()
					: null;
			tabViewComponentsGelExecAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refGelExec );
			tabViewComponentsGelExecAttrScrollPane = new ScrollPane();
			tabViewComponentsGelExecAttrScrollPane.setFitToWidth( true );
			tabViewComponentsGelExecAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsGelExecAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsGelExecAttrScrollPane.setContent( tabViewComponentsGelExecAttrPane );
		}
		return( tabViewComponentsGelExecAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsBodyGelAttrScrollPane() {
		if( tabViewComponentsBodyGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refBodyGel =
				( focus != null )
					? focus.getOptionalComponentsBodyGel()
					: null;
			tabViewComponentsBodyGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refBodyGel );
			tabViewComponentsBodyGelAttrScrollPane = new ScrollPane();
			tabViewComponentsBodyGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsBodyGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsBodyGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsBodyGelAttrScrollPane.setContent( tabViewComponentsBodyGelAttrPane );
		}
		return( tabViewComponentsBodyGelAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsSrcBundleGelAttrScrollPane() {
		if( tabViewComponentsSrcBundleGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refSrcBundleGel =
				( focus != null )
					? focus.getOptionalComponentsSrcBundleGel()
					: null;
			tabViewComponentsSrcBundleGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refSrcBundleGel );
			tabViewComponentsSrcBundleGelAttrScrollPane = new ScrollPane();
			tabViewComponentsSrcBundleGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsSrcBundleGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsSrcBundleGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsSrcBundleGelAttrScrollPane.setContent( tabViewComponentsSrcBundleGelAttrPane );
		}
		return( tabViewComponentsSrcBundleGelAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsBasePackageGelAttrScrollPane() {
		if( tabViewComponentsBasePackageGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refBasePackageGel =
				( focus != null )
					? focus.getOptionalComponentsBasePackageGel()
					: null;
			tabViewComponentsBasePackageGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refBasePackageGel );
			tabViewComponentsBasePackageGelAttrScrollPane = new ScrollPane();
			tabViewComponentsBasePackageGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsBasePackageGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsBasePackageGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsBasePackageGelAttrScrollPane.setContent( tabViewComponentsBasePackageGelAttrPane );
		}
		return( tabViewComponentsBasePackageGelAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsModuleNameGelAttrScrollPane() {
		if( tabViewComponentsModuleNameGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refModuleNameGel =
				( focus != null )
					? focus.getOptionalComponentsModuleNameGel()
					: null;
			tabViewComponentsModuleNameGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refModuleNameGel );
			tabViewComponentsModuleNameGelAttrScrollPane = new ScrollPane();
			tabViewComponentsModuleNameGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsModuleNameGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsModuleNameGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsModuleNameGelAttrScrollPane.setContent( tabViewComponentsModuleNameGelAttrPane );
		}
		return( tabViewComponentsModuleNameGelAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsSubPackageGelAttrScrollPane() {
		if( tabViewComponentsSubPackageGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refSubPackageGel =
				( focus != null )
					? focus.getOptionalComponentsSubPackageGel()
					: null;
			tabViewComponentsSubPackageGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refSubPackageGel );
			tabViewComponentsSubPackageGelAttrScrollPane = new ScrollPane();
			tabViewComponentsSubPackageGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsSubPackageGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsSubPackageGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsSubPackageGelAttrScrollPane.setContent( tabViewComponentsSubPackageGelAttrPane );
		}
		return( tabViewComponentsSubPackageGelAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsExpClassGelAttrScrollPane() {
		if( tabViewComponentsExpClassGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refExpClassGel =
				( focus != null )
					? focus.getOptionalComponentsExpClassGel()
					: null;
			tabViewComponentsExpClassGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refExpClassGel );
			tabViewComponentsExpClassGelAttrScrollPane = new ScrollPane();
			tabViewComponentsExpClassGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsExpClassGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsExpClassGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsExpClassGelAttrScrollPane.setContent( tabViewComponentsExpClassGelAttrPane );
		}
		return( tabViewComponentsExpClassGelAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsExpKeyNameGelAttrScrollPane() {
		if( tabViewComponentsExpKeyNameGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refExpKeyNameGel =
				( focus != null )
					? focus.getOptionalComponentsExpKeyNameGel()
					: null;
			tabViewComponentsExpKeyNameGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refExpKeyNameGel );
			tabViewComponentsExpKeyNameGelAttrScrollPane = new ScrollPane();
			tabViewComponentsExpKeyNameGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsExpKeyNameGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsExpKeyNameGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsExpKeyNameGelAttrScrollPane.setContent( tabViewComponentsExpKeyNameGelAttrPane );
		}
		return( tabViewComponentsExpKeyNameGelAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsExpFileNameGelAttrScrollPane() {
		if( tabViewComponentsExpFileNameGelAttrScrollPane == null ) {
			IGiKbGenFileObj focus = (IGiKbGenFileObj)getJavaFXFocusAsGenFile();
			IGiKbGelExecutableObj refExpFileNameGel =
				( focus != null )
					? focus.getOptionalComponentsExpFileNameGel()
					: null;
			tabViewComponentsExpFileNameGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refExpFileNameGel );
			tabViewComponentsExpFileNameGelAttrScrollPane = new ScrollPane();
			tabViewComponentsExpFileNameGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsExpFileNameGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsExpFileNameGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsExpFileNameGelAttrScrollPane.setContent( tabViewComponentsExpFileNameGelAttrPane );
		}
		return( tabViewComponentsExpFileNameGelAttrScrollPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
	if( tabViewComponentsGelExecAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsGelExecAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsBodyGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsBodyGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsSrcBundleGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsSrcBundleGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsBasePackageGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsBasePackageGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsModuleNameGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsModuleNameGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsSubPackageGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsSubPackageGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsExpClassGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsExpClassGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsExpKeyNameGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsExpKeyNameGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsExpFileNameGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsExpFileNameGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	}
}
