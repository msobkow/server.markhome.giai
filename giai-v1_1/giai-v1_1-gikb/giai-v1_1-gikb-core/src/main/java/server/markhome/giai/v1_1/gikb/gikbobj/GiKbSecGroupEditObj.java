// Description: Java 25 edit object instance implementation for GiKb SecGroup.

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

public class GiKbSecGroupEditObj
	implements IGiKbSecGroupEditObj
{
	protected IGiKbSecGroupObj orig;
	protected IGiKbSecGroup rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected IGiKbClusterObj requiredContainerCluster;
	protected List<IGiKbSecGrpIncObj> optionalComponentsInclude;
	protected List<IGiKbSecGrpMembObj> optionalComponentsMember;
	protected List<IGiKbSecGrpIncObj> requiredChildrenIncByGroup;
	protected List<IGiKbSecGroupFormObj> optionalComponentsForm;

	public GiKbSecGroupEditObj( IGiKbSecGroupObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbSecGroup origRec = orig.getRec();
		rec.set( origRec );
		requiredContainerCluster = null;
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbSecGroup rec = getRec();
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
			IGiKbSecGroup rec = getRec();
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
		return( ((IGiKbSchemaObj)orig.getSchema()).getSecGroupTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SecGroup" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbClusterObj scope = getRequiredContainerCluster();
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
	public IGiKbSecGroupObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbSecGroupObj retobj = getSchema().getSecGroupTableObj().realiseSecGroup( (IGiKbSecGroupObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSecGroup().forget();
	}

	@Override
	public IGiKbSecGroupObj read() {
		IGiKbSecGroupObj retval = getOrigAsSecGroup().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecGroupObj read( boolean forceRead ) {
		IGiKbSecGroupObj retval = getOrigAsSecGroup().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecGroupObj create() {
		copyRecToOrig();
		IGiKbSecGroupObj retobj = ((IGiKbSchemaObj)getOrigAsSecGroup().getSchema()).getSecGroupTableObj().createSecGroup( getOrigAsSecGroup() );
		if( retobj == getOrigAsSecGroup() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbSecGroupEditObj update() {
		getSchema().getSecGroupTableObj().updateSecGroup( (IGiKbSecGroupObj)this );
		return( null );
	}

	@Override
	public GiKbSecGroupEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSecGroupTableObj().deleteSecGroup( getOrigAsSecGroup() );
		return( null );
	}

	@Override
	public IGiKbSecGroupTableObj getSecGroupTable() {
		return( orig.getSchema().getSecGroupTableObj() );
	}

	@Override
	public IGiKbSecGroupEditObj getEdit() {
		return( (IGiKbSecGroupEditObj)this );
	}

	@Override
	public IGiKbSecGroupEditObj getEditAsSecGroup() {
		return( (IGiKbSecGroupEditObj)this );
	}

	@Override
	public IGiKbSecGroupEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbSecGroupObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbSecGroupObj getOrigAsSecGroup() {
		return( (IGiKbSecGroupObj)orig );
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
	public IGiKbSecGroup getRec() {
		if( rec == null ) {
			rec = getOrigAsSecGroup().getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecGroup value ) {
		if( rec != value ) {
			rec = value;
			requiredContainerCluster = null;
		}
	}

	@Override
	public IGiKbSecGroup getSecGroupRec() {
		return( (IGiKbSecGroup)getRec() );
	}

	@Override
	public IGiKbSecGroupPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbSecGroupPKey value ) {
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
	public long getRequiredClusterId() {
		return( getPKey().getRequiredClusterId() );
	}

	@Override
	public int getRequiredSecGroupId() {
		return( getPKey().getRequiredSecGroupId() );
	}

	@Override
	public void setRequiredSecGroupId(int value) {
		if ((getPKey().getRequiredSecGroupId() != value ) || ( getSecGroupRec().getRequiredSecGroupId() != value )) {
			getPKey().setRequiredSecGroupId(value);
			getSecGroupRec().setRequiredSecGroupId( value );
			requiredContainerCluster = null;
			optionalComponentsInclude = null;
			optionalComponentsMember = null;
			requiredChildrenIncByGroup = null;
			optionalComponentsForm = null;
		}
	}

	@Override
	public String getRequiredName() {
		return( getSecGroupRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getSecGroupRec().getRequiredName() != value ) {
			getSecGroupRec().setRequiredName( value );
		}
	}

	@Override
	public boolean getRequiredIsVisible() {
		return( getSecGroupRec().getRequiredIsVisible() );
	}

	@Override
	public void setRequiredIsVisible( boolean value ) {
		if( getSecGroupRec().getRequiredIsVisible() != value ) {
			getSecGroupRec().setRequiredIsVisible( value );
		}
	}

	@Override
	public IGiKbClusterObj getRequiredContainerCluster() {
		return( getRequiredContainerCluster( false ) );
	}

	@Override
	public IGiKbClusterObj getRequiredContainerCluster( boolean forceRead ) {
		if( forceRead || ( requiredContainerCluster == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbClusterObj obj = ((IGiKbSchemaObj)getOrigAsSecGroup().getSchema()).getClusterTableObj().readClusterByIdIdx( getPKey().getRequiredClusterId() );
				requiredContainerCluster = obj;
				if( obj != null ) {
					requiredContainerCluster = obj;
				}
			}
		}
		return( requiredContainerCluster );
	}

	@Override
	public void setRequiredContainerCluster( IGiKbClusterObj value ) {
		if( rec == null ) {
			getSecGroupRec();
		}
		if( value != null ) {
			requiredContainerCluster = value;
			getSecGroupRec().setRequiredContainerCluster(value.getClusterRec());
		}
		requiredContainerCluster = value;
	}

	@Override
	public List<IGiKbSecGrpIncObj> getOptionalComponentsInclude() {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpIncObj> getOptionalComponentsInclude( boolean forceRead ) {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalComponentsMember() {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalComponentsMember( boolean forceRead ) {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpIncObj> getRequiredChildrenIncByGroup() {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByIncludeIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpIncObj> getRequiredChildrenIncByGroup( boolean forceRead ) {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByIncludeIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGroupFormObj> getOptionalComponentsForm() {
		List<IGiKbSecGroupFormObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGroupFormTableObj().readSecGroupFormByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGroupFormObj> getOptionalComponentsForm( boolean forceRead ) {
		List<IGiKbSecGroupFormObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGroupFormTableObj().readSecGroupFormByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredClusterId(getPKey().getRequiredClusterId());
			rec.getPKey().setRequiredSecGroupId(getPKey().getRequiredSecGroupId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredClusterId(rec.getPKey().getRequiredClusterId());
			getPKey().setRequiredSecGroupId(rec.getPKey().getRequiredSecGroupId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbSecGroup origRec = getOrigAsSecGroup().getSecGroupRec();
		IGiKbSecGroup myRec = getSecGroupRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbSecGroup origRec = getOrigAsSecGroup().getSecGroupRec();
		IGiKbSecGroup myRec = getSecGroupRec();
		myRec.set( origRec );
	}
}
