// Description: Java 25 edit object instance implementation for BusModel IndexTweak.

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

public class BusModelIndexTweakEditObj
	extends BusModelTweakEditObj

	implements IBusModelIndexTweakEditObj
{
	protected IBusModelIndexObj requiredContainerIndexDef;

	public BusModelIndexTweakEditObj( IBusModelIndexTweakObj argOrig ) {
		super( argOrig );
		requiredContainerIndexDef = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getIndexTweakTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "IndexTweak" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelIndexObj scope = getRequiredContainerIndexDef();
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
	public IBusModelTweakObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IBusModelIndexTweakObj retobj = getSchema().getIndexTweakTableObj().realiseIndexTweak( (IBusModelIndexTweakObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsIndexTweak().forget();
	}

	@Override
	public IBusModelTweakObj create() {
		copyRecToOrig();
		IBusModelIndexTweakObj retobj = ((IBusModelSchemaObj)getOrigAsIndexTweak().getSchema()).getIndexTweakTableObj().createIndexTweak( getOrigAsIndexTweak() );
		if( retobj == getOrigAsIndexTweak() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelTweakEditObj update() {
		getSchema().getIndexTweakTableObj().updateIndexTweak( (IBusModelIndexTweakObj)this );
		return( null );
	}

	@Override
	public BusModelTweakEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getIndexTweakTableObj().deleteIndexTweak( getOrigAsIndexTweak() );
		return( null );
	}

	@Override
	public IBusModelIndexTweakTableObj getIndexTweakTable() {
		return( orig.getSchema().getIndexTweakTableObj() );
	}

	@Override
	public IBusModelIndexTweakEditObj getEditAsIndexTweak() {
		return( (IBusModelIndexTweakEditObj)this );
	}

	@Override
	public IBusModelIndexTweakObj getOrigAsIndexTweak() {
		return( (IBusModelIndexTweakObj)orig );
	}

	@Override
	public IBusModelTweak getRec() {
		if( rec == null ) {
			rec = getOrigAsIndexTweak().getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryIndexTweak().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelTweak value ) {
		if( rec != value ) {
			super.setRec( value );
			requiredContainerIndexDef = null;
		}
	}

	@Override
	public IBusModelIndexTweak getIndexTweakRec() {
		return( (IBusModelIndexTweak)getRec() );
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
	public ICFKeyHash384 getRequiredIndexId() {
		return( getIndexTweakRec().getRequiredIndexId() );
	}

	@Override
	public void setRequiredContainerScopeDef( IBusModelScopeObj value ) {
		final String S_ProcName = "BusModelIndexTweakEditObj.setRequiredContainerScopeDef() ";
		if( value == null ) {
			setRequiredContainerIndexDef( null );
		}
		else if( ! ( value instanceof IBusModelIndexObj ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRequiredContainerScopeDef",
				"value",
				value,
				"IBusModelIndexObj" );
		}
		else {
			setRequiredContainerIndexDef( (IBusModelIndexObj)value );
		}
	}

	@Override
	public IBusModelIndexObj getRequiredContainerIndexDef() {
		return( getRequiredContainerIndexDef( false ) );
	}

	@Override
	public IBusModelIndexObj getRequiredContainerIndexDef( boolean forceRead ) {
		if( forceRead || ( requiredContainerIndexDef == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelIndexObj obj = ((IBusModelSchemaObj)getOrigAsIndexTweak().getSchema()).getIndexTableObj().readIndexByIdIdx( getIndexTweakRec().getRequiredIndexId() );
				requiredContainerIndexDef = obj;
				if( obj != null ) {
					requiredContainerIndexDef = obj;
				}
			}
		}
		return( requiredContainerIndexDef );
	}

	@Override
	public void setRequiredContainerIndexDef( IBusModelIndexObj value ) {
		if( rec == null ) {
			getIndexTweakRec();
		}
		if( value != null ) {
			requiredContainerIndexDef = value;
			getIndexTweakRec().setRequiredContainerIndexDef(value.getIndexRec());
		}
		requiredContainerIndexDef = value;
			super.setRequiredContainerScopeDef( value );
	}

	@Override
	public void copyRecToOrig() {
		IBusModelIndexTweak origRec = getOrigAsIndexTweak().getIndexTweakRec();
		IBusModelIndexTweak myRec = getIndexTweakRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelIndexTweak origRec = getOrigAsIndexTweak().getIndexTweakRec();
		IBusModelIndexTweak myRec = getIndexTweakRec();
		myRec.set( origRec );
	}
}
