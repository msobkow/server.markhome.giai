// Description: Java 25 JavaFX Element TabPane implementation for Cluster.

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
 *	GiKbJavaFXClusterEltTabPane JavaFX Element TabPane implementation
 *	for Cluster.
 */
public class GiKbJavaFXClusterEltTabPane
extends CFTabPane
implements IGiKbJavaFXClusterPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabComponentsHostNodeList = "Optional Components Host Node";
	protected CFTab tabComponentsHostNode = null;
	public final String LABEL_TabComponentsTenantList = "Optional Components Tenant";
	protected CFTab tabComponentsTenant = null;
	public final String LABEL_TabComponentsSecAppList = "Optional Components Security Application";
	protected CFTab tabComponentsSecApp = null;
	public final String LABEL_TabComponentsSecGroupList = "Optional Components Security Group";
	protected CFTab tabComponentsSecGroup = null;
	public final String LABEL_TabComponentsSysClusterList = "Optional Components System Cluster";
	protected CFTab tabComponentsSysCluster = null;
	protected CFBorderPane tabViewComponentsHostNodeListPane = null;
	protected CFBorderPane tabViewComponentsTenantListPane = null;
	protected CFBorderPane tabViewComponentsSecAppListPane = null;
	protected CFBorderPane tabViewComponentsSecGroupListPane = null;
	protected CFBorderPane tabViewComponentsSysClusterListPane = null;

	public GiKbJavaFXClusterEltTabPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbClusterObj argFocus ) {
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
		setJavaFXFocusAsCluster( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabComponentsHostNode = new CFTab();
		tabComponentsHostNode.setText( LABEL_TabComponentsHostNodeList );
		tabComponentsHostNode.setContent( getTabViewComponentsHostNodeListPane() );
		getTabs().add( tabComponentsHostNode );
		tabComponentsTenant = new CFTab();
		tabComponentsTenant.setText( LABEL_TabComponentsTenantList );
		tabComponentsTenant.setContent( getTabViewComponentsTenantListPane() );
		getTabs().add( tabComponentsTenant );
		tabComponentsSecApp = new CFTab();
		tabComponentsSecApp.setText( LABEL_TabComponentsSecAppList );
		tabComponentsSecApp.setContent( getTabViewComponentsSecAppListPane() );
		getTabs().add( tabComponentsSecApp );
		tabComponentsSecGroup = new CFTab();
		tabComponentsSecGroup.setText( LABEL_TabComponentsSecGroupList );
		tabComponentsSecGroup.setContent( getTabViewComponentsSecGroupListPane() );
		getTabs().add( tabComponentsSecGroup );
		tabComponentsSysCluster = new CFTab();
		tabComponentsSysCluster.setText( LABEL_TabComponentsSysClusterList );
		tabComponentsSysCluster.setContent( getTabViewComponentsSysClusterListPane() );
		getTabs().add( tabComponentsSysCluster );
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
		if( ( value == null ) || ( value instanceof IGiKbClusterObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbClusterObj" );
		}
	}

	public void setJavaFXFocusAsCluster( IGiKbClusterObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbClusterObj getJavaFXFocusAsCluster() {
		return( (IGiKbClusterObj)getJavaFXFocus() );
	}

	protected class RefreshComponentsHostNodeList
	implements ICFRefreshCallback
	{
		public RefreshComponentsHostNodeList() {
		}

		public void refreshMe() {
			Collection<IGiKbHostNodeObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsHostNode( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsHostNodeListPane();
			IGiKbJavaFXHostNodePaneList jpList = (IGiKbJavaFXHostNodePaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsHostNodeListPane() {
		if( tabViewComponentsHostNodeListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsHostNodeListPane = javafxSchema.getHostNodeFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsHostNodeList(), false );
		}
		return( tabViewComponentsHostNodeListPane );
	}

	protected class RefreshComponentsTenantList
	implements ICFRefreshCallback
	{
		public RefreshComponentsTenantList() {
		}

		public void refreshMe() {
			Collection<IGiKbTenantObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsTenant( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsTenantListPane();
			IGiKbJavaFXTenantPaneList jpList = (IGiKbJavaFXTenantPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsTenantListPane() {
		if( tabViewComponentsTenantListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsTenantListPane = javafxSchema.getTenantFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsTenantList(), false );
		}
		return( tabViewComponentsTenantListPane );
	}

	protected class RefreshComponentsSecAppList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSecAppList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecAppObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSecApp( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSecAppListPane();
			IGiKbJavaFXSecAppPaneList jpList = (IGiKbJavaFXSecAppPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSecAppListPane() {
		if( tabViewComponentsSecAppListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSecAppListPane = javafxSchema.getSecAppFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSecAppList(), false );
		}
		return( tabViewComponentsSecAppListPane );
	}

	protected class RefreshComponentsSecGroupList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSecGroupList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecGroupObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSecGroup( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSecGroupListPane();
			IGiKbJavaFXSecGroupPaneList jpList = (IGiKbJavaFXSecGroupPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSecGroupListPane() {
		if( tabViewComponentsSecGroupListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSecGroupListPane = javafxSchema.getSecGroupFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSecGroupList(), false );
		}
		return( tabViewComponentsSecGroupListPane );
	}

	protected class RefreshComponentsSysClusterList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSysClusterList() {
		}

		public void refreshMe() {
			Collection<IGiKbSysClusterObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSysCluster( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSysClusterListPane();
			IGiKbJavaFXSysClusterPaneList jpList = (IGiKbJavaFXSysClusterPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSysClusterListPane() {
		if( tabViewComponentsSysClusterListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSysClusterListPane = javafxSchema.getSysClusterFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSysClusterList(), false );
		}
		return( tabViewComponentsSysClusterListPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
		if( tabViewComponentsHostNodeListPane != null ) {
			((IGiKbJavaFXHostNodePaneCommon)tabViewComponentsHostNodeListPane).setPaneMode( value );
		}
		if( tabViewComponentsTenantListPane != null ) {
			((IGiKbJavaFXTenantPaneCommon)tabViewComponentsTenantListPane).setPaneMode( value );
		}
		if( tabViewComponentsSecAppListPane != null ) {
			((IGiKbJavaFXSecAppPaneCommon)tabViewComponentsSecAppListPane).setPaneMode( value );
		}
		if( tabViewComponentsSecGroupListPane != null ) {
			((IGiKbJavaFXSecGroupPaneCommon)tabViewComponentsSecGroupListPane).setPaneMode( value );
		}
		if( tabViewComponentsSysClusterListPane != null ) {
			((IGiKbJavaFXSysClusterPaneCommon)tabViewComponentsSysClusterListPane).setPaneMode( value );
		}
	}
}
