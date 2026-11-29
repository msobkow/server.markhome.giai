// Description: Java 25 edit object instance implementation for GiKb TSecGroup.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbTSecGroupEditObj
	implements IGiKbTSecGroupEditObj
{
	protected IGiKbTSecGroupObj orig;
	protected IGiKbTSecGroup rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected IGiKbTenantObj requiredContainerTenant;
	protected List<IGiKbTSecGrpIncObj> optionalComponentsInclude;
	protected List<IGiKbTSecGrpMembObj> optionalComponentsMember;
	protected List<IGiKbTSecGrpIncObj> requiredChildrenIncByGroup;

	public GiKbTSecGroupEditObj( IGiKbTSecGroupObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbTSecGroup origRec = orig.getRec();
		rec.set( origRec );
		requiredContainerTenant = null;
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbTSecGroup rec = getRec();
			createdBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getCreatedByUserId() );
		}
		return( createdBy );
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( getRec().getCreatedAt() );
	}

	@Override
	public IGiKbSecUserObj getUpdatedBy() {
		if( updatedBy == null ) {
			IGiKbTSecGroup rec = getRec();
			updatedBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public void setCreatedBy( IGiKbSecUserObj value ) {
		createdBy = value;
		if( value != null ) {
			getRec().setCreatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		getRec().setCreatedAt( value );
	}

	@Override
	public void setUpdatedBy( IGiKbSecUserObj value ) {
		updatedBy = value;
		if( value != null ) {
			getRec().setUpdatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		getRec().setUpdatedAt( value );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getTSecGroupTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "TSecGroup" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbTenantObj scope = getRequiredContainerTenant();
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
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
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
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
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
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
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
	public String getObjFullName() {
		String fullName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	@Override
	public IGiKbTSecGroupObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbTSecGroupObj retobj = getSchema().getTSecGroupTableObj().realiseTSecGroup( (IGiKbTSecGroupObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsTSecGroup().forget();
	}

	@Override
	public IGiKbTSecGroupObj read() {
		IGiKbTSecGroupObj retval = getOrigAsTSecGroup().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbTSecGroupObj read( boolean forceRead ) {
		IGiKbTSecGroupObj retval = getOrigAsTSecGroup().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbTSecGroupObj create() {
		copyRecToOrig();
		IGiKbTSecGroupObj retobj = ((IGiKbSchemaObj)getOrigAsTSecGroup().getSchema()).getTSecGroupTableObj().createTSecGroup( getOrigAsTSecGroup() );
		if( retobj == getOrigAsTSecGroup() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbTSecGroupEditObj update() {
		getSchema().getTSecGroupTableObj().updateTSecGroup( (IGiKbTSecGroupObj)this );
		return( null );
	}

	@Override
	public GiKbTSecGroupEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getTSecGroupTableObj().deleteTSecGroup( getOrigAsTSecGroup() );
		return( null );
	}

	@Override
	public IGiKbTSecGroupTableObj getTSecGroupTable() {
		return( orig.getSchema().getTSecGroupTableObj() );
	}

	@Override
	public IGiKbTSecGroupEditObj getEdit() {
		return( (IGiKbTSecGroupEditObj)this );
	}

	@Override
	public IGiKbTSecGroupEditObj getEditAsTSecGroup() {
		return( (IGiKbTSecGroupEditObj)this );
	}

	@Override
	public IGiKbTSecGroupEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbTSecGroupObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbTSecGroupObj getOrigAsTSecGroup() {
		return( (IGiKbTSecGroupObj)orig );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IGiKbTSecGroup getRec() {
		if( rec == null ) {
			rec = getOrigAsTSecGroup().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbTSecGroup value ) {
		if( rec != value ) {
			rec = value;
			requiredContainerTenant = null;
		}
	}

	@Override
	public IGiKbTSecGroup getTSecGroupRec() {
		return( (IGiKbTSecGroup)getRec() );
	}

	@Override
	public IGiKbTSecGroupPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbTSecGroupPKey value ) {
		orig.setPKey( value );
		copyPKeyToRec();
	}

	@Override
	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	@Override
	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public int getRequiredTSecGroupId() {
		return( getPKey().getRequiredTSecGroupId() );
	}

	@Override
	public void setRequiredTSecGroupId(int value) {
		if ((getPKey().getRequiredTSecGroupId() != value ) || ( getTSecGroupRec().getRequiredTSecGroupId() != value )) {
			getPKey().setRequiredTSecGroupId(value);
			getTSecGroupRec().setRequiredTSecGroupId( value );
			requiredContainerTenant = null;
			optionalComponentsInclude = null;
			optionalComponentsMember = null;
			requiredChildrenIncByGroup = null;
		}
	}

	@Override
	public String getRequiredName() {
		return( getTSecGroupRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getTSecGroupRec().getRequiredName() != value ) {
			getTSecGroupRec().setRequiredName( value );
		}
	}

	@Override
	public boolean getRequiredIsVisible() {
		return( getTSecGroupRec().getRequiredIsVisible() );
	}

	@Override
	public void setRequiredIsVisible( boolean value ) {
		if( getTSecGroupRec().getRequiredIsVisible() != value ) {
			getTSecGroupRec().setRequiredIsVisible( value );
		}
	}

	@Override
	public IGiKbTenantObj getRequiredContainerTenant() {
		return( getRequiredContainerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredContainerTenant( boolean forceRead ) {
		if( forceRead || ( requiredContainerTenant == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbTenantObj obj = ((IGiKbSchemaObj)getOrigAsTSecGroup().getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId() );
				requiredContainerTenant = obj;
				if( obj != null ) {
					requiredContainerTenant = obj;
				}
			}
		}
		return( requiredContainerTenant );
	}

	@Override
	public void setRequiredContainerTenant( IGiKbTenantObj value ) {
		if( rec == null ) {
			getTSecGroupRec();
		}
		if( value != null ) {
			requiredContainerTenant = value;
			getTSecGroupRec().setRequiredContainerTenant(value.getTenantRec());
		}
		requiredContainerTenant = value;
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getOptionalComponentsInclude() {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getOptionalComponentsInclude( boolean forceRead ) {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalComponentsMember() {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalComponentsMember( boolean forceRead ) {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getRequiredChildrenIncByGroup() {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByIncludeIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getRequiredChildrenIncByGroup( boolean forceRead ) {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByIncludeIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredTSecGroupId(getPKey().getRequiredTSecGroupId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredTSecGroupId(rec.getPKey().getRequiredTSecGroupId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbTSecGroup origRec = getOrigAsTSecGroup().getTSecGroupRec();
		IGiKbTSecGroup myRec = getTSecGroupRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbTSecGroup origRec = getOrigAsTSecGroup().getTSecGroupRec();
		IGiKbTSecGroup myRec = getTSecGroupRec();
		myRec.set( origRec );
	}
}
