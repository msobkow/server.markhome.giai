// Description: Java 25 edit object instance implementation for BusModel Table.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.busmodel.busmodelobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public class BusModelTableEditObj
	extends BusModelScopeEditObj

	implements IBusModelTableEditObj
{
	protected IBusModelSchemaDefObj requiredContainerSchemaDef;
	protected IBusModelSchemaDefObj optionalLookupDefSchema;
	protected List<IBusModelRelationObj> optionalComponentsRelation;
	protected IBusModelIndexObj optionalLookupLookupIndex;
	protected IBusModelIndexObj optionalLookupAltIndex;
	protected IBusModelTableObj optionalLookupQualTable;
	protected List<IBusModelIndexObj> optionalComponentsIndex;
	protected IBusModelIndexObj optionalLookupPrimaryIndex;
	protected List<IBusModelValueObj> optionalComponentsColumns;
	protected List<IBusModelRelationObj> optionalChildrenReverseRelations;
	protected List<IBusModelChainObj> optionalComponentsChains;
	protected List<IBusModelDelTopDepObj> optionalComponentsDelDep;
	protected List<IBusModelClearTopDepObj> optionalComponentsClearDep;
	protected List<IBusModelServerMethodObj> optionalComponentsServerMethods;
	protected List<IBusModelTweakObj> optionalComponentsTweaks;

	public BusModelTableEditObj( IBusModelTableObj argOrig ) {
		super( argOrig );
		requiredContainerSchemaDef = null;
		optionalLookupDefSchema = null;
		optionalLookupLookupIndex = null;
		optionalLookupAltIndex = null;
		optionalLookupQualTable = null;
		optionalLookupPrimaryIndex = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getTableTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "Table" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelSchemaDefObj scope = getRequiredContainerSchemaDef();
		return( scope );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredName");
				}
				String natNextName = nextName;
				subObj = ((IBusModelSchemaObj)getSchema()).getRelationTableObj().readRelationByUNameIdx( getRequiredId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredName");
				}
				String natNextName = nextName;
				subObj = ((IBusModelSchemaObj)getSchema()).getIndexTableObj().readIndexByUNameIdx( getRequiredId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredName");
				}
				String natNextName = nextName;
				subObj = ((IBusModelSchemaObj)getSchema()).getValueTableObj().readValueByUNameIdx( getRequiredId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredName");
				}
				String natNextName = nextName;
				subObj = ((IBusModelSchemaObj)getSchema()).getChainTableObj().readChainByUNameIdx( getRequiredId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredName");
				}
				String natNextName = nextName;
				subObj = ((IBusModelSchemaObj)getSchema()).getServerMethodTableObj().readServerMethodByUNameIdx( getRequiredId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredName");
				}
				String natNextName = nextName;
				subObj = ((IBusModelSchemaObj)getSchema()).getTweakTableObj().readTweakByUNameIdx( getRequiredId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
				container = null;
			}
			else if( container instanceof IBusModelSchemaDefObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public IBusModelScopeObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IBusModelTableObj retobj = getSchema().getTableTableObj().realiseTable( (IBusModelTableObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsTable().forget();
	}

	@Override
	public IBusModelScopeObj create() {
		copyRecToOrig();
		IBusModelTableObj retobj = ((IBusModelSchemaObj)getOrigAsTable().getSchema()).getTableTableObj().createTable( getOrigAsTable() );
		if( retobj == getOrigAsTable() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelScopeEditObj update() {
		getSchema().getTableTableObj().updateTable( (IBusModelTableObj)this );
		return( null );
	}

	@Override
	public BusModelScopeEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getTableTableObj().deleteTable( getOrigAsTable() );
		return( null );
	}

	@Override
	public IBusModelTableTableObj getTableTable() {
		return( orig.getSchema().getTableTableObj() );
	}

	@Override
	public IBusModelTableEditObj getEditAsTable() {
		return( (IBusModelTableEditObj)this );
	}

	@Override
	public IBusModelTableObj getOrigAsTable() {
		return( (IBusModelTableObj)orig );
	}

	@Override
	public IBusModelScope getRec() {
		if( rec == null ) {
			rec = getOrigAsTable().getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryTable().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelScope value ) {
		if( rec != value ) {
			super.setRec( value );
			requiredContainerSchemaDef = null;
			optionalLookupDefSchema = null;
			optionalLookupLookupIndex = null;
			optionalLookupAltIndex = null;
			optionalLookupQualTable = null;
			optionalLookupPrimaryIndex = null;
		}
	}

	@Override
	public IBusModelTable getTableRec() {
		return( (IBusModelTable)getRec() );
	}

	@Override
	public ICFKeyHash384 getRequiredId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredId(ICFKeyHash384 value) {
		if (getPKey() != value) {
			setPKey(value);
		}
	}

	@Override
	public ICFKeyHash384 getRequiredSchemaDefId() {
		return( getTableRec().getRequiredSchemaDefId() );
	}

	@Override
	public ICFKeyHash384 getOptionalDefSchemaId() {
		return( getTableRec().getOptionalDefSchemaId() );
	}

	@Override
	public String getRequiredName() {
		return( getTableRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getTableRec().getRequiredName() != value ) {
			getTableRec().setRequiredName( value );
		}
	}

	@Override
	public String getOptionalDbName() {
		return( getTableRec().getOptionalDbName() );
	}

	@Override
	public void setOptionalDbName( String value ) {
		if( getTableRec().getOptionalDbName() != value ) {
			getTableRec().setOptionalDbName( value );
		}
	}

	@Override
	public String getOptionalShortName() {
		return( getTableRec().getOptionalShortName() );
	}

	@Override
	public void setOptionalShortName( String value ) {
		if( getTableRec().getOptionalShortName() != value ) {
			getTableRec().setOptionalShortName( value );
		}
	}

	@Override
	public String getOptionalLabel() {
		return( getTableRec().getOptionalLabel() );
	}

	@Override
	public void setOptionalLabel( String value ) {
		if( getTableRec().getOptionalLabel() != value ) {
			getTableRec().setOptionalLabel( value );
		}
	}

	@Override
	public String getOptionalShortDescription() {
		return( getTableRec().getOptionalShortDescription() );
	}

	@Override
	public void setOptionalShortDescription( String value ) {
		if( getTableRec().getOptionalShortDescription() != value ) {
			getTableRec().setOptionalShortDescription( value );
		}
	}

	@Override
	public String getOptionalDescription() {
		return( getTableRec().getOptionalDescription() );
	}

	@Override
	public void setOptionalDescription( String value ) {
		if( getTableRec().getOptionalDescription() != value ) {
			getTableRec().setOptionalDescription( value );
		}
	}

	@Override
	public boolean getRequiredPageData() {
		return( getTableRec().getRequiredPageData() );
	}

	@Override
	public void setRequiredPageData( boolean value ) {
		if( getTableRec().getRequiredPageData() != value ) {
			getTableRec().setRequiredPageData( value );
		}
	}

	@Override
	public ICFKeyHash384 getOptionalPrimaryIndexId() {
		return( getTableRec().getOptionalPrimaryIndexId() );
	}

	@Override
	public String getRequiredTableClassCode() {
		return( getTableRec().getRequiredTableClassCode() );
	}

	@Override
	public void setRequiredTableClassCode( String value ) {
		if( getTableRec().getRequiredTableClassCode() != value ) {
			getTableRec().setRequiredTableClassCode( value );
		}
	}

	@Override
	public ICFKeyHash384 getOptionalLookupIndexId() {
		return( getTableRec().getOptionalLookupIndexId() );
	}

	@Override
	public ICFKeyHash384 getOptionalAltIndexId() {
		return( getTableRec().getOptionalAltIndexId() );
	}

	@Override
	public ICFKeyHash384 getOptionalQualifyingTableId() {
		return( getTableRec().getOptionalQualifyingTableId() );
	}

	@Override
	public boolean getRequiredIsInstantiable() {
		return( getTableRec().getRequiredIsInstantiable() );
	}

	@Override
	public void setRequiredIsInstantiable( boolean value ) {
		if( getTableRec().getRequiredIsInstantiable() != value ) {
			getTableRec().setRequiredIsInstantiable( value );
		}
	}

	@Override
	public boolean getRequiredHasHistory() {
		return( getTableRec().getRequiredHasHistory() );
	}

	@Override
	public void setRequiredHasHistory( boolean value ) {
		if( getTableRec().getRequiredHasHistory() != value ) {
			getTableRec().setRequiredHasHistory( value );
		}
	}

	@Override
	public boolean getRequiredHasAuditColumns() {
		return( getTableRec().getRequiredHasAuditColumns() );
	}

	@Override
	public void setRequiredHasAuditColumns( boolean value ) {
		if( getTableRec().getRequiredHasAuditColumns() != value ) {
			getTableRec().setRequiredHasAuditColumns( value );
		}
	}

	@Override
	public boolean getRequiredIsMutable() {
		return( getTableRec().getRequiredIsMutable() );
	}

	@Override
	public void setRequiredIsMutable( boolean value ) {
		if( getTableRec().getRequiredIsMutable() != value ) {
			getTableRec().setRequiredIsMutable( value );
		}
	}

	@Override
	public boolean getRequiredIsServerOnly() {
		return( getTableRec().getRequiredIsServerOnly() );
	}

	@Override
	public void setRequiredIsServerOnly( boolean value ) {
		if( getTableRec().getRequiredIsServerOnly() != value ) {
			getTableRec().setRequiredIsServerOnly( value );
		}
	}

	@Override
	public IBusModelPubSchema.LoaderBehaviourEnum getRequiredLoaderBehaviour() {
		return( getTableRec().getRequiredLoaderBehaviour() );
	}

	@Override
	public void setRequiredLoaderBehaviour( IBusModelPubSchema.LoaderBehaviourEnum value ) {
		if( getTableRec().getRequiredLoaderBehaviour() != value ) {
			getTableRec().setRequiredLoaderBehaviour( value );
		}
	}

	@Override
	public IBusModelPubSchema.SecScopeEnum getRequiredSecScope() {
		return( getTableRec().getRequiredSecScope() );
	}

	@Override
	public void setRequiredSecScope( IBusModelPubSchema.SecScopeEnum value ) {
		if( getTableRec().getRequiredSecScope() != value ) {
			getTableRec().setRequiredSecScope( value );
		}
	}

	@Override
	public IBusModelPubSchema.CodeVisibilityEnum getRequiredCodeVis() {
		return( getTableRec().getRequiredCodeVis() );
	}

	@Override
	public void setRequiredCodeVis( IBusModelPubSchema.CodeVisibilityEnum value ) {
		if( getTableRec().getRequiredCodeVis() != value ) {
			getTableRec().setRequiredCodeVis( value );
		}
	}

	@Override
	public IBusModelSchemaDefObj getRequiredContainerSchemaDef() {
		return( getRequiredContainerSchemaDef( false ) );
	}

	@Override
	public IBusModelSchemaDefObj getRequiredContainerSchemaDef( boolean forceRead ) {
		if( forceRead || ( requiredContainerSchemaDef == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelSchemaDefObj obj = ((IBusModelSchemaObj)getOrigAsTable().getSchema()).getSchemaDefTableObj().readSchemaDefByIdIdx( getTableRec().getRequiredSchemaDefId() );
				requiredContainerSchemaDef = obj;
				if( obj != null ) {
					requiredContainerSchemaDef = obj;
				}
			}
		}
		return( requiredContainerSchemaDef );
	}

	@Override
	public void setRequiredContainerSchemaDef( IBusModelSchemaDefObj value ) {
		if( rec == null ) {
			getTableRec();
		}
		if( value != null ) {
			requiredContainerSchemaDef = value;
			getTableRec().setRequiredContainerSchemaDef(value.getSchemaDefRec());
		}
		requiredContainerSchemaDef = value;
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupDefSchema() {
		return( getOptionalLookupDefSchema( false ) );
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupDefSchema( boolean forceRead ) {
		if( forceRead || ( optionalLookupDefSchema == null ) ) {
			boolean anyMissing = false;
			if( getTableRec().getOptionalDefSchemaId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelSchemaDefObj obj = ((IBusModelSchemaObj)getOrigAsTable().getSchema()).getSchemaDefTableObj().readSchemaDefByIdIdx( getTableRec().getOptionalDefSchemaId() );
				optionalLookupDefSchema = obj;
			}
		}
		return( optionalLookupDefSchema );
	}

	@Override
	public void setOptionalLookupDefSchema( IBusModelSchemaDefObj value ) {
		if( rec == null ) {
			getTableRec();
		}
		if( value != null ) {
			optionalLookupDefSchema = value;
			getTableRec().setOptionalLookupDefSchema(value.getSchemaDefRec());
		}
		else {
			optionalLookupDefSchema = null;
			getTableRec().setOptionalLookupDefSchema((IBusModelSchemaDef)null);
		}
		optionalLookupDefSchema = value;
	}

	@Override
	public List<IBusModelRelationObj> getOptionalComponentsRelation() {
		List<IBusModelRelationObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getRelationTableObj().readRelationByRelTableIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelRelationObj> getOptionalComponentsRelation( boolean forceRead ) {
		List<IBusModelRelationObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getRelationTableObj().readRelationByRelTableIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public IBusModelIndexObj getOptionalLookupLookupIndex() {
		return( getOptionalLookupLookupIndex( false ) );
	}

	@Override
	public IBusModelIndexObj getOptionalLookupLookupIndex( boolean forceRead ) {
		if( forceRead || ( optionalLookupLookupIndex == null ) ) {
			boolean anyMissing = false;
			if( getTableRec().getOptionalLookupIndexId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelIndexObj obj = ((IBusModelSchemaObj)getOrigAsTable().getSchema()).getIndexTableObj().readIndexByIdIdx( getTableRec().getOptionalLookupIndexId() );
				optionalLookupLookupIndex = obj;
			}
		}
		return( optionalLookupLookupIndex );
	}

	@Override
	public void setOptionalLookupLookupIndex( IBusModelIndexObj value ) {
		if( rec == null ) {
			getTableRec();
		}
		if( value != null ) {
			optionalLookupLookupIndex = value;
			getTableRec().setOptionalLookupLookupIndex(value.getIndexRec());
		}
		else {
			optionalLookupLookupIndex = null;
			getTableRec().setOptionalLookupLookupIndex((IBusModelIndex)null);
		}
		optionalLookupLookupIndex = value;
	}

	@Override
	public IBusModelIndexObj getOptionalLookupAltIndex() {
		return( getOptionalLookupAltIndex( false ) );
	}

	@Override
	public IBusModelIndexObj getOptionalLookupAltIndex( boolean forceRead ) {
		if( forceRead || ( optionalLookupAltIndex == null ) ) {
			boolean anyMissing = false;
			if( getTableRec().getOptionalAltIndexId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelIndexObj obj = ((IBusModelSchemaObj)getOrigAsTable().getSchema()).getIndexTableObj().readIndexByIdIdx( getTableRec().getOptionalAltIndexId() );
				optionalLookupAltIndex = obj;
			}
		}
		return( optionalLookupAltIndex );
	}

	@Override
	public void setOptionalLookupAltIndex( IBusModelIndexObj value ) {
		if( rec == null ) {
			getTableRec();
		}
		if( value != null ) {
			optionalLookupAltIndex = value;
			getTableRec().setOptionalLookupAltIndex(value.getIndexRec());
		}
		else {
			optionalLookupAltIndex = null;
			getTableRec().setOptionalLookupAltIndex((IBusModelIndex)null);
		}
		optionalLookupAltIndex = value;
	}

	@Override
	public IBusModelTableObj getOptionalLookupQualTable() {
		return( getOptionalLookupQualTable( false ) );
	}

	@Override
	public IBusModelTableObj getOptionalLookupQualTable( boolean forceRead ) {
		if( forceRead || ( optionalLookupQualTable == null ) ) {
			boolean anyMissing = false;
			if( getTableRec().getOptionalQualifyingTableId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelTableObj obj = ((IBusModelSchemaObj)getOrigAsTable().getSchema()).getTableTableObj().readTableByIdIdx( getTableRec().getOptionalQualifyingTableId() );
				optionalLookupQualTable = obj;
			}
		}
		return( optionalLookupQualTable );
	}

	@Override
	public void setOptionalLookupQualTable( IBusModelTableObj value ) {
		if( rec == null ) {
			getTableRec();
		}
		if( value != null ) {
			optionalLookupQualTable = value;
			getTableRec().setOptionalLookupQualTable(value.getTableRec());
		}
		else {
			optionalLookupQualTable = null;
			getTableRec().setOptionalLookupQualTable((IBusModelTable)null);
		}
		optionalLookupQualTable = value;
	}

	@Override
	public List<IBusModelIndexObj> getOptionalComponentsIndex() {
		List<IBusModelIndexObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getIndexTableObj().readIndexByIdxTableIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelIndexObj> getOptionalComponentsIndex( boolean forceRead ) {
		List<IBusModelIndexObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getIndexTableObj().readIndexByIdxTableIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public IBusModelIndexObj getOptionalLookupPrimaryIndex() {
		return( getOptionalLookupPrimaryIndex( false ) );
	}

	@Override
	public IBusModelIndexObj getOptionalLookupPrimaryIndex( boolean forceRead ) {
		if( forceRead || ( optionalLookupPrimaryIndex == null ) ) {
			boolean anyMissing = false;
			if( getTableRec().getOptionalPrimaryIndexId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelIndexObj obj = ((IBusModelSchemaObj)getOrigAsTable().getSchema()).getIndexTableObj().readIndexByIdIdx( getTableRec().getOptionalPrimaryIndexId() );
				optionalLookupPrimaryIndex = obj;
			}
		}
		return( optionalLookupPrimaryIndex );
	}

	@Override
	public void setOptionalLookupPrimaryIndex( IBusModelIndexObj value ) {
		if( rec == null ) {
			getTableRec();
		}
		if( value != null ) {
			optionalLookupPrimaryIndex = value;
			getTableRec().setOptionalLookupPrimaryIndex(value.getIndexRec());
		}
		else {
			optionalLookupPrimaryIndex = null;
			getTableRec().setOptionalLookupPrimaryIndex((IBusModelIndex)null);
		}
		optionalLookupPrimaryIndex = value;
	}

	@Override
	public List<IBusModelValueObj> getOptionalComponentsColumns() {
		List<IBusModelValueObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getValueTableObj().readValueByScopeIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelValueObj> getOptionalComponentsColumns( boolean forceRead ) {
		List<IBusModelValueObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getValueTableObj().readValueByScopeIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelRelationObj> getOptionalChildrenReverseRelations() {
		List<IBusModelRelationObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getRelationTableObj().readRelationByToTblIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelRelationObj> getOptionalChildrenReverseRelations( boolean forceRead ) {
		List<IBusModelRelationObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getRelationTableObj().readRelationByToTblIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelChainObj> getOptionalComponentsChains() {
		List<IBusModelChainObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getChainTableObj().readChainByChainTableIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelChainObj> getOptionalComponentsChains( boolean forceRead ) {
		List<IBusModelChainObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getChainTableObj().readChainByChainTableIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelDelTopDepObj> getOptionalComponentsDelDep() {
		List<IBusModelDelTopDepObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getDelTopDepTableObj().readDelTopDepByDelTopDepTblIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelDelTopDepObj> getOptionalComponentsDelDep( boolean forceRead ) {
		List<IBusModelDelTopDepObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getDelTopDepTableObj().readDelTopDepByDelTopDepTblIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelClearTopDepObj> getOptionalComponentsClearDep() {
		List<IBusModelClearTopDepObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getClearTopDepTableObj().readClearTopDepByClrTopDepTblIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelClearTopDepObj> getOptionalComponentsClearDep( boolean forceRead ) {
		List<IBusModelClearTopDepObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getClearTopDepTableObj().readClearTopDepByClrTopDepTblIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelServerMethodObj> getOptionalComponentsServerMethods() {
		List<IBusModelServerMethodObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getServerMethodTableObj().readServerMethodByMethTableIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelServerMethodObj> getOptionalComponentsServerMethods( boolean forceRead ) {
		List<IBusModelServerMethodObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getServerMethodTableObj().readServerMethodByMethTableIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelTweakObj> getOptionalComponentsTweaks() {
		List<IBusModelTweakObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getTweakTableObj().readTweakByScopeIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelTweakObj> getOptionalComponentsTweaks( boolean forceRead ) {
		List<IBusModelTweakObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getTweakTableObj().readTweakByScopeIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public void copyRecToOrig() {
		IBusModelTable origRec = getOrigAsTable().getTableRec();
		IBusModelTable myRec = getTableRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelTable origRec = getOrigAsTable().getTableRec();
		IBusModelTable myRec = getTableRec();
		myRec.set( origRec );
	}

	public List<IBusModelRelationObj> getOnlyOwnerRelations() {
		IBusModelTableObj tableDef;
		IBusModelRelationObj relationDef = null;
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		Iterator<IBusModelRelationObj> childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext()) {
			relationDef = childrenRelations.next();
			if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Owner ) {
				list.add(relationDef);
			}
		}

		IBusModelRelationObj superClass = getSuperClassRelation();
		while( superClass != null ) {
			tableDef = superClass.getRequiredLookupToTable();
			childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
			while (childrenRelations.hasNext()) {
				relationDef = childrenRelations.next();
				if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Owner ) {
					list.add(relationDef);
				}
			}
			superClass = tableDef.getSuperClassRelation();
		}

		childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext()) {
			relationDef = childrenRelations.next();
			if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Container ) {
				list.add(relationDef);
			}
		}

		superClass = getSuperClassRelation();
		while( superClass != null ) {
			tableDef = superClass.getRequiredLookupToTable();
			childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
			while (childrenRelations.hasNext()) {
				relationDef = childrenRelations.next();
				if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Container ) {
					list.add(relationDef);
				}
			}
			superClass = tableDef.getSuperClassRelation();
		}

		return( list );
	}

	public List<IBusModelRelationObj> getContainerOwnerRelations() {
		IBusModelTableObj tableDef;
		IBusModelRelationObj relationDef = null;
		IBusModelSchema.RelationTypeEnum relType;
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		Iterator<IBusModelRelationObj> childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext()) {
			relationDef = childrenRelations.next();
			relType = relationDef.getRequiredRelationType();
			if( ( relType == IBusModelSchema.RelationTypeEnum.Owner )
			 || ( relType == IBusModelSchema.RelationTypeEnum.Parent )
			 || ( relType == IBusModelSchema.RelationTypeEnum.Container ) )
			{
				list.add(relationDef);
			}
		}

		IBusModelRelationObj superClass = getSuperClassRelation();
		while( superClass != null ) {
			tableDef = superClass.getRequiredLookupToTable();
			childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
			while (childrenRelations.hasNext()) {
				relationDef = childrenRelations.next();
				relType = relationDef.getRequiredRelationType();
				if( ( relType == IBusModelSchema.RelationTypeEnum.Owner )
				 || ( relType == IBusModelSchema.RelationTypeEnum.Parent )
				 || ( relType == IBusModelSchema.RelationTypeEnum.Container ) )
				{
					list.add(relationDef);
				}
			}
			superClass = tableDef.getSuperClassRelation();
		}

		return( list );
	}

	public IBusModelRelationObj getContainerRelation() {
		IBusModelRelationObj relationDef;
		Iterator<IBusModelRelationObj> childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext()) {
			relationDef = childrenRelations.next();
			if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Container ) {
				return( relationDef );
			}
		}
		return( null );
	}

	public IBusModelRelationObj getInheritedContainerRelation() {
		IBusModelRelationObj inheritedContainerRelation = null;
		IBusModelRelationObj relationDef;
		Iterator<IBusModelRelationObj> childrenRelations;
		IBusModelTableObj tableDef = this;
		while( ( inheritedContainerRelation == null ) && ( tableDef != null ) ) {
			childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
			while (childrenRelations.hasNext()) {
				relationDef = childrenRelations.next();
				if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Container ) {
					return( relationDef );
				}
			}
			relationDef = tableDef.getSuperClassRelation();
			if( relationDef == null ) {
				tableDef = null;
			}
			else {
				tableDef = relationDef.getRequiredLookupToTable();
			}
		}
		return( null );
	}

	public IBusModelRelationObj getOwnerRelation() {
		IBusModelRelationObj relationDef;
		Iterator<IBusModelRelationObj> childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext()) {
			relationDef = childrenRelations.next();
			if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Owner ) {
				return( relationDef );
			}
		}
		return( null );
	}

	public IBusModelRelationObj getInheritedOwnerRelation() {
		IBusModelTableObj tableDef = this;
		IBusModelRelationObj inheritedOwnerRelation = null;
		IBusModelRelationObj relationDef;
		Iterator<IBusModelRelationObj> childrenRelations;
		while( ( inheritedOwnerRelation == null ) && ( tableDef != null ) ) {
			childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
			while (childrenRelations.hasNext()) {
				relationDef = childrenRelations.next();
				if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Owner ) {
					return( relationDef );
				}
			}
			relationDef = tableDef.getSuperClassRelation();
			if( relationDef == null ) {
				tableDef = null;
			}
			else {
				tableDef = relationDef.getRequiredLookupToTable();
			}
		}
		return( null );
	}

	public List<IBusModelRelationObj> getOwnerLookupRelations() {
		IBusModelSchema.RelationTypeEnum relType;
		IBusModelRelationObj relationDef;
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		Iterator<IBusModelRelationObj> childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext())
		{
			relationDef = childrenRelations.next();
			relType = relationDef.getRequiredRelationType();
			if( ( relType == IBusModelSchema.RelationTypeEnum.Parent )
			 || ( relType == IBusModelSchema.RelationTypeEnum.Container )
			 || ( relType == IBusModelSchema.RelationTypeEnum.Lookup )
			 || ( relType == IBusModelSchema.RelationTypeEnum.Owner ) )
			{
				list.add(relationDef);
			}
		}
		return( list );
	}

	public List<IBusModelRelationObj> getOwnerContainerNamedLookupChainRelations() {
		IBusModelSchema.RelationTypeEnum relType;
		IBusModelRelationObj relationDef;
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		List<IBusModelChainObj> componentChains = getOptionalComponentsChains();
		Iterator<IBusModelRelationObj> childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext()) {
			relationDef = childrenRelations.next();
			relType = relationDef.getRequiredRelationType();
			if( relType == IBusModelSchema.RelationTypeEnum.Superclass ) {
				;
			}
			else if( ( relType == IBusModelSchema.RelationTypeEnum.Container )
				|| ( relType == IBusModelSchema.RelationTypeEnum.Owner ) )
			{
				list.add(relationDef);
			}
			else {
				if( ! relationDef.getRequiredIsXsdContainer() ) {
					IBusModelIndexObj toIndex = relationDef.getRequiredLookupToIndex();
					if( toIndex.getRequiredIsUnique() ) {
						boolean referencedByChain = false;
						Iterator<IBusModelChainObj> iterChain = componentChains.iterator();
						while( ( ! referencedByChain ) && iterChain.hasNext() ) {
							IBusModelChainObj chain = iterChain.next();
							if( chain.getRequiredLookupPrevRel() == relationDef ) {
								referencedByChain = true;
							}
							else if( chain.getRequiredLookupNextRel() == relationDef ) {
								referencedByChain = true;
							}
						}
						if( referencedByChain ) {
							list.add( relationDef );
						}
						else {
							IBusModelTableObj toTable = relationDef.getRequiredLookupToTable();
							IBusModelIndexObj lookupIndex = toTable.getOptionalLookupLookupIndex();
							while( ( lookupIndex == null ) && ( toTable != null ) ) {
								IBusModelRelationObj superRelation = toTable.getSuperClassRelation();
								if( superRelation != null ) {
									toTable = superRelation.getRequiredLookupToTable();
									if( toTable != null ) {
										lookupIndex = toTable.getOptionalLookupLookupIndex();
									}
								}
								else {
									toTable = null;
								}
							}
							if( lookupIndex != null ) {
								list.add( relationDef );
							}
						}
					}
				}
			}
		}
		return( list );
	}

	public List<IBusModelAtomObj> getChildrenAtoms() {
		List<IBusModelAtomObj> list = new LinkedList<IBusModelAtomObj>();
		Iterator<IBusModelValueObj> childrenColumns = getOptionalComponentsColumns().iterator();
		while (childrenColumns.hasNext())
		{
			IBusModelValueObj colDef = childrenColumns.next();
			if( colDef instanceof IBusModelAtomObj)
			{
				list.add( (IBusModelAtomObj)colDef);
			}
		}
		return( list );
	}

	public IBusModelRelationObj getSuperClassRelation() {
		Iterator<IBusModelRelationObj> childrenRelations = getOptionalComponentsRelation().iterator();
		while (childrenRelations.hasNext())
		{
			IBusModelRelationObj relationDef = childrenRelations.next();
			if( relationDef.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Superclass ) {
				return( relationDef );
			}
		}
		return( null );
	}

	public List<IBusModelRelationObj> getSubClassRelations() {
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		Iterator<IBusModelRelationObj> reverseRelations = getOptionalChildrenReverseRelations().iterator();
		while (reverseRelations.hasNext())
		{
			IBusModelRelationObj reverseRelation = reverseRelations.next();
			if( reverseRelation.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Superclass ) {
				list.add(reverseRelation);
			}
		}
		return( list );
	}

	public IBusModelIndexObj getPrimaryKeyIndex() {
		IBusModelIndexObj primaryIndex = getOptionalLookupPrimaryIndex();
		return( primaryIndex );
	}

	public List<IBusModelRelationObj> getFactoryOwnerRelations() {
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		Iterator<IBusModelRelationObj> ownerRelations = getContainerOwnerRelations().iterator();
		while (ownerRelations.hasNext())
		{
			// throw new NotImplementedException();
			IBusModelRelationObj ownerRelation = ownerRelations.next();
			if( ownerRelation.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Superclass ) {
				list.add(ownerRelation);
			}
		}
		return( list );
	}

	public List<IBusModelIndexObj> getInheritedIndexes() {
		List<IBusModelIndexObj> list = new LinkedList<IBusModelIndexObj>();
		IBusModelRelationObj superClassRelation = getSuperClassRelation();
		if( superClassRelation != null)
		{
			Iterator<IBusModelIndexObj> superClassInheritedIndexes
				= superClassRelation.getRequiredLookupToTable().getInheritedIndexes().iterator();
			while (superClassInheritedIndexes.hasNext())
			{
				list.add(superClassInheritedIndexes.next());
			}
			Iterator<IBusModelIndexObj> myIndexes = getChildrenIndexes().iterator();
			while( myIndexes.hasNext() )
			{
				list.add( myIndexes.next() );
			}
		}
		return( list );
	}

	public List<IBusModelIndexObj> getChildrenIndexes() {
		Iterator<IBusModelIndexObj> iter = getOptionalComponentsIndex().iterator();
		List<IBusModelIndexObj> list = new LinkedList<IBusModelIndexObj>();
		while( iter.hasNext() ) {
			list.add( iter.next() );
		}
		return( list );
	}

	public List<IBusModelRelationObj> getInheritedRelations() {
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		IBusModelRelationObj superClassRelation = getSuperClassRelation();
		if( superClassRelation != null)
		{
			Iterator<IBusModelRelationObj> superClassInheritedRelations
				= superClassRelation.getRequiredLookupToTable().getInheritedRelations().iterator();
			while (superClassInheritedRelations.hasNext())
			{
				list.add(superClassInheritedRelations.next());
			}
			Iterator<IBusModelRelationObj> myRelations = getChildrenRelations().iterator();
			while (myRelations.hasNext())
			{
				list.add(myRelations.next());
			}
		}
		return( list );
	}

	public List<IBusModelRelationObj> getChildrenRelations() {
		List<IBusModelRelationObj> childrenRelations = new LinkedList<IBusModelRelationObj>();
		Collection<IBusModelRelationObj> cltn = getOptionalComponentsRelation();
		Iterator<IBusModelRelationObj> iter = cltn.iterator();
		while( iter.hasNext() ) {
			childrenRelations.add( iter.next() );
		}
		return( childrenRelations );
	}
}
