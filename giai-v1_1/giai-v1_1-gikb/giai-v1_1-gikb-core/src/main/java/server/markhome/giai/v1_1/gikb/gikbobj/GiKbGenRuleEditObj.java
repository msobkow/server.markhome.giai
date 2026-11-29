// Description: Java 25 edit object instance implementation for GiKb GenRule.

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

public class GiKbGenRuleEditObj
	extends GiKbGenItemEditObj

	implements IGiKbGenRuleEditObj
{
	protected IGiKbGelExecutableObj optionalComponentsBodyGel;

	public GiKbGenRuleEditObj( IGiKbGenRuleObj argOrig ) {
		super( argOrig );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGenRuleTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GenRule" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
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
	public IGiKbGenItemObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGenRuleObj retobj = getSchema().getGenRuleTableObj().realiseGenRule( (IGiKbGenRuleObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGenRule().forget();
	}

	@Override
	public IGiKbGenItemObj create() {
		copyRecToOrig();
		IGiKbGenRuleObj retobj = ((IGiKbSchemaObj)getOrigAsGenRule().getSchema()).getGenRuleTableObj().createGenRule( getOrigAsGenRule() );
		if( retobj == getOrigAsGenRule() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGenItemEditObj update() {
		getSchema().getGenRuleTableObj().updateGenRule( (IGiKbGenRuleObj)this );
		return( null );
	}

	@Override
	public GiKbGenItemEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGenRuleTableObj().deleteGenRule( getOrigAsGenRule() );
		return( null );
	}

	@Override
	public IGiKbGenRuleTableObj getGenRuleTable() {
		return( orig.getSchema().getGenRuleTableObj() );
	}

	@Override
	public IGiKbGenRuleEditObj getEditAsGenRule() {
		return( (IGiKbGenRuleEditObj)this );
	}

	@Override
	public IGiKbGenRuleObj getOrigAsGenRule() {
		return( (IGiKbGenRuleObj)orig );
	}

	@Override
	public IGiKbGenItem getRec() {
		if( rec == null ) {
			rec = getOrigAsGenRule().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGenItem value ) {
		if( rec != value ) {
			super.setRec( value );
		}
	}

	@Override
	public IGiKbGenRule getGenRuleRec() {
		return( (IGiKbGenRule)getRec() );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredCartridgeId() {
		return( getPKey().getRequiredCartridgeId() );
	}

	@Override
	public long getRequiredItemId() {
		return( getPKey().getRequiredItemId() );
	}

	@Override
	public void setRequiredItemId(long value) {
		if ((getPKey().getRequiredItemId() != value ) || ( getGenItemRec().getRequiredItemId() != value )) {
			getPKey().setRequiredItemId(value);
			getGenItemRec().setRequiredItemId( value );
		}
	}

	@Override
	public String getRequiredDefinedNear() {
		return( getGenRuleRec().getRequiredDefinedNear() );
	}

	@Override
	public void setRequiredDefinedNear( String value ) {
		if( getGenRuleRec().getRequiredDefinedNear() != value ) {
			getGenRuleRec().setRequiredDefinedNear( value );
		}
	}

	@Override
	public String getRequiredBody() {
		return( getGenRuleRec().getRequiredBody() );
	}

	@Override
	public void setRequiredBody( String value ) {
		if( getGenRuleRec().getRequiredBody() != value ) {
			getGenRuleRec().setRequiredBody( value );
		}
	}

	@Override
	public Long getOptionalBodyTenantId() {
		return( getGenRuleRec().getOptionalBodyTenantId() );
	}

	@Override
	public void setOptionalBodyTenantId( Long value ) {
		if( getGenRuleRec().getOptionalBodyTenantId() != value ) {
			getGenRuleRec().setOptionalBodyTenantId( value );
			optionalComponentsBodyGel = null;
		}
	}

	@Override
	public Long getOptionalBodyGelCacheId() {
		return( getGenRuleRec().getOptionalBodyGelCacheId() );
	}

	@Override
	public void setOptionalBodyGelCacheId( Long value ) {
		if( getGenRuleRec().getOptionalBodyGelCacheId() != value ) {
			getGenRuleRec().setOptionalBodyGelCacheId( value );
			optionalComponentsBodyGel = null;
		}
	}

	@Override
	public Long getOptionalBodyGelId() {
		return( getGenRuleRec().getOptionalBodyGelId() );
	}

	@Override
	public void setOptionalBodyGelId( Long value ) {
		if( getGenRuleRec().getOptionalBodyGelId() != value ) {
			getGenRuleRec().setOptionalBodyGelId( value );
			optionalComponentsBodyGel = null;
		}
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBodyGel() {
		return( getOptionalComponentsBodyGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBodyGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsBodyGel == null ) ) {
			boolean anyMissing = false;
			if( getGenRuleRec().getOptionalBodyTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenRuleRec().getOptionalBodyGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenRuleRec().getOptionalBodyGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenRule().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenRuleRec().getOptionalBodyTenantId(),
					getGenRuleRec().getOptionalBodyGelCacheId(),
					getGenRuleRec().getOptionalBodyGelId() );
				optionalComponentsBodyGel = obj;
			}
		}
		return( optionalComponentsBodyGel );
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGenRule origRec = getOrigAsGenRule().getGenRuleRec();
		IGiKbGenRule myRec = getGenRuleRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGenRule origRec = getOrigAsGenRule().getGenRuleRec();
		IGiKbGenRule myRec = getGenRuleRec();
		myRec.set( origRec );
	}
}
