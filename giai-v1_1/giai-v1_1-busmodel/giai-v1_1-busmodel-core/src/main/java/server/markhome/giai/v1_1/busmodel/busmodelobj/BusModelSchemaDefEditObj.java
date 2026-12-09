// Description: Java 25 edit object instance implementation for BusModel SchemaDef.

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

public class BusModelSchemaDefEditObj
	extends BusModelScopeEditObj

	implements IBusModelSchemaDefEditObj
{
	protected IInterNetMinorVersionObj requiredContainerMinorVersion;
	protected List<IBusModelTableObj> optionalComponentsTables;
	protected List<IBusModelValueObj> optionalComponentsTypes;
	protected List<IBusModelSchemaRefObj> optionalComponentsSchemaRefs;
	protected List<IBusModelTweakObj> optionalComponentsTweaks;
	protected List<IBusModelSchemaRoleObj> optionalComponentsRoles;
	protected ISecureTenantObj requiredOwnerCTenant;

	public BusModelSchemaDefEditObj( IBusModelSchemaDefObj argOrig ) {
		super( argOrig );
		requiredContainerMinorVersion = null;
		requiredOwnerCTenant = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getSchemaDefTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SchemaDef" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IInterNetMinorVersionObj scope = getRequiredContainerMinorVersion();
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
				subObj = ((IBusModelSchemaObj)getSchema()).getTableTableObj().readTableByUNameIdx( getRequiredId(),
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
				subObj = ((IBusModelSchemaObj)getSchema()).getTweakTableObj().readTweakByUNameIdx( getRequiredId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( subObj == null ) {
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
			else if( container instanceof IBusModelSubProjectObj ) {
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
		IBusModelSchemaDefObj retobj = getSchema().getSchemaDefTableObj().realiseSchemaDef( (IBusModelSchemaDefObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSchemaDef().forget();
	}

	@Override
	public IBusModelScopeObj create() {
		copyRecToOrig();
		IBusModelSchemaDefObj retobj = ((IBusModelSchemaObj)getOrigAsSchemaDef().getSchema()).getSchemaDefTableObj().createSchemaDef( getOrigAsSchemaDef() );
		if( retobj == getOrigAsSchemaDef() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelScopeEditObj update() {
		getSchema().getSchemaDefTableObj().updateSchemaDef( (IBusModelSchemaDefObj)this );
		return( null );
	}

	@Override
	public BusModelScopeEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSchemaDefTableObj().deleteSchemaDef( getOrigAsSchemaDef() );
		return( null );
	}

	@Override
	public IBusModelSchemaDefTableObj getSchemaDefTable() {
		return( orig.getSchema().getSchemaDefTableObj() );
	}

	@Override
	public IBusModelSchemaDefEditObj getEditAsSchemaDef() {
		return( (IBusModelSchemaDefEditObj)this );
	}

	@Override
	public IBusModelSchemaDefObj getOrigAsSchemaDef() {
		return( (IBusModelSchemaDefObj)orig );
	}

	@Override
	public IBusModelScope getRec() {
		if( rec == null ) {
			rec = getOrigAsSchemaDef().getSchema().getBusModelBackingStore().getBusModelFactory().getFactorySchemaDef().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelScope value ) {
		if( rec != value ) {
			super.setRec( value );
			requiredContainerMinorVersion = null;
			requiredOwnerCTenant = null;
		}
	}

	@Override
	public IBusModelSchemaDef getSchemaDefRec() {
		return( (IBusModelSchemaDef)getRec() );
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
	public ICFKeyHash384 getRequiredCTenantId() {
		return( getSchemaDefRec().getRequiredCTenantId() );
	}

	@Override
	public ICFKeyHash384 getRequiredMinorVersionId() {
		return( getSchemaDefRec().getRequiredMinorVersionId() );
	}

	@Override
	public String getRequiredName() {
		return( getSchemaDefRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getSchemaDefRec().getRequiredName() != value ) {
			getSchemaDefRec().setRequiredName( value );
		}
	}

	@Override
	public String getOptionalDbName() {
		return( getSchemaDefRec().getOptionalDbName() );
	}

	@Override
	public void setOptionalDbName( String value ) {
		if( getSchemaDefRec().getOptionalDbName() != value ) {
			getSchemaDefRec().setOptionalDbName( value );
		}
	}

	@Override
	public String getOptionalShortName() {
		return( getSchemaDefRec().getOptionalShortName() );
	}

	@Override
	public void setOptionalShortName( String value ) {
		if( getSchemaDefRec().getOptionalShortName() != value ) {
			getSchemaDefRec().setOptionalShortName( value );
		}
	}

	@Override
	public String getOptionalLabel() {
		return( getSchemaDefRec().getOptionalLabel() );
	}

	@Override
	public void setOptionalLabel( String value ) {
		if( getSchemaDefRec().getOptionalLabel() != value ) {
			getSchemaDefRec().setOptionalLabel( value );
		}
	}

	@Override
	public String getOptionalShortDescription() {
		return( getSchemaDefRec().getOptionalShortDescription() );
	}

	@Override
	public void setOptionalShortDescription( String value ) {
		if( getSchemaDefRec().getOptionalShortDescription() != value ) {
			getSchemaDefRec().setOptionalShortDescription( value );
		}
	}

	@Override
	public String getOptionalDescription() {
		return( getSchemaDefRec().getOptionalDescription() );
	}

	@Override
	public void setOptionalDescription( String value ) {
		if( getSchemaDefRec().getOptionalDescription() != value ) {
			getSchemaDefRec().setOptionalDescription( value );
		}
	}

	@Override
	public String getRequiredCopyrightPeriod() {
		return( getSchemaDefRec().getRequiredCopyrightPeriod() );
	}

	@Override
	public void setRequiredCopyrightPeriod( String value ) {
		if( getSchemaDefRec().getRequiredCopyrightPeriod() != value ) {
			getSchemaDefRec().setRequiredCopyrightPeriod( value );
		}
	}

	@Override
	public String getRequiredCopyrightHolder() {
		return( getSchemaDefRec().getRequiredCopyrightHolder() );
	}

	@Override
	public void setRequiredCopyrightHolder( String value ) {
		if( getSchemaDefRec().getRequiredCopyrightHolder() != value ) {
			getSchemaDefRec().setRequiredCopyrightHolder( value );
		}
	}

	@Override
	public String getRequiredAuthorEMail() {
		return( getSchemaDefRec().getRequiredAuthorEMail() );
	}

	@Override
	public void setRequiredAuthorEMail( String value ) {
		if( getSchemaDefRec().getRequiredAuthorEMail() != value ) {
			getSchemaDefRec().setRequiredAuthorEMail( value );
		}
	}

	@Override
	public String getRequiredProjectURL() {
		return( getSchemaDefRec().getRequiredProjectURL() );
	}

	@Override
	public void setRequiredProjectURL( String value ) {
		if( getSchemaDefRec().getRequiredProjectURL() != value ) {
			getSchemaDefRec().setRequiredProjectURL( value );
		}
	}

	@Override
	public String getRequiredPublishURI() {
		return( getSchemaDefRec().getRequiredPublishURI() );
	}

	@Override
	public void setRequiredPublishURI( String value ) {
		if( getSchemaDefRec().getRequiredPublishURI() != value ) {
			getSchemaDefRec().setRequiredPublishURI( value );
		}
	}

	@Override
	public IInterNetMinorVersionObj getRequiredContainerMinorVersion() {
		return( getRequiredContainerMinorVersion( false ) );
	}

	@Override
	public IInterNetMinorVersionObj getRequiredContainerMinorVersion( boolean forceRead ) {
		if( forceRead || ( requiredContainerMinorVersion == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IInterNetMinorVersionObj obj = ((IBusModelSchemaObj)getOrigAsSchemaDef().getSchema()).getMinorVersionTableObj().readMinorVersionByIdIdx( getSchemaDefRec().getRequiredMinorVersionId() );
				requiredContainerMinorVersion = obj;
				if( obj != null ) {
					requiredContainerMinorVersion = obj;
				}
			}
		}
		return( requiredContainerMinorVersion );
	}

	@Override
	public void setRequiredContainerMinorVersion( IInterNetMinorVersionObj value ) {
		if( rec == null ) {
			getSchemaDefRec();
		}
		if( value != null ) {
			requiredContainerMinorVersion = value;
			getSchemaDefRec().setRequiredContainerMinorVersion(value.getMinorVersionRec());
		}
		requiredContainerMinorVersion = value;
	}

	@Override
	public List<IBusModelTableObj> getOptionalComponentsTables() {
		List<IBusModelTableObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getTableTableObj().readTableBySchemaDefIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelTableObj> getOptionalComponentsTables( boolean forceRead ) {
		List<IBusModelTableObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getTableTableObj().readTableBySchemaDefIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelValueObj> getOptionalComponentsTypes() {
		List<IBusModelValueObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getValueTableObj().readValueByScopeIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelValueObj> getOptionalComponentsTypes( boolean forceRead ) {
		List<IBusModelValueObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getValueTableObj().readValueByScopeIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelSchemaRefObj> getOptionalComponentsSchemaRefs() {
		List<IBusModelSchemaRefObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getSchemaRefTableObj().readSchemaRefBySchemaIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelSchemaRefObj> getOptionalComponentsSchemaRefs( boolean forceRead ) {
		List<IBusModelSchemaRefObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getSchemaRefTableObj().readSchemaRefBySchemaIdx( getPKey(),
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
	public List<IBusModelSchemaRoleObj> getOptionalComponentsRoles() {
		List<IBusModelSchemaRoleObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getSchemaRoleTableObj().readSchemaRoleBySchemaIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelSchemaRoleObj> getOptionalComponentsRoles( boolean forceRead ) {
		List<IBusModelSchemaRoleObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getSchemaRoleTableObj().readSchemaRoleBySchemaIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public ISecureTenantObj getRequiredOwnerCTenant() {
		return( getRequiredOwnerCTenant( false ) );
	}

	@Override
	public ISecureTenantObj getRequiredOwnerCTenant( boolean forceRead ) {
		if( forceRead || ( requiredOwnerCTenant == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				ISecureTenantObj obj = ((IBusModelSchemaObj)getOrigAsSchemaDef().getSchema()).getTenantTableObj().readTenantByIdIdx( getSchemaDefRec().getRequiredCTenantId() );
				requiredOwnerCTenant = obj;
			}
		}
		return( requiredOwnerCTenant );
	}

	@Override
	public void setRequiredOwnerCTenant( ISecureTenantObj value ) {
		if( rec == null ) {
			getSchemaDefRec();
		}
		if( value != null ) {
			requiredOwnerCTenant = value;
			getSchemaDefRec().setRequiredOwnerCTenant(value.getTenantRec());
		}
		requiredOwnerCTenant = value;
			super.setRequiredOwnerTenant( value );
	}

	@Override
	public void copyRecToOrig() {
		IBusModelSchemaDef origRec = getOrigAsSchemaDef().getSchemaDefRec();
		IBusModelSchemaDef myRec = getSchemaDefRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelSchemaDef origRec = getOrigAsSchemaDef().getSchemaDefRec();
		IBusModelSchemaDef myRec = getSchemaDefRec();
		myRec.set( origRec );
	}
}
