// Description: Java 25 Table Object implementation for GelInstruction.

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

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbGelInstructionTableObj
	implements IGiKbGelInstructionTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelInstruction.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelInstruction.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> allGelInstruction;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > > indexByChainIdx;
	public static String TABLE_NAME = "GelInstruction";
	public static String TABLE_DBNAME = "gelinst";

	public GiKbGelInstructionTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelInstructionObj>();
		allGelInstruction = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}

	public GiKbGelInstructionTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelInstructionObj>();
		allGelInstruction = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelInstructionTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(GiKbGelInstructionTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allGelInstruction = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		List<IGiKbGelInstructionObj> toForget = new LinkedList<IGiKbGelInstructionObj>();
		IGiKbGelInstructionObj cur = null;
		Iterator<IGiKbGelInstructionObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelInstructionObj.
	 */
	@Override
	public IGiKbGelInstructionObj newInstance() {
		IGiKbGelInstructionObj inst = new GiKbGelInstructionObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelInstructionObj.
	 */
	@Override
	public IGiKbGelInstructionEditObj newEditInstance( IGiKbGelInstructionObj orig ) {
		IGiKbGelInstructionEditObj edit = new GiKbGelInstructionEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelInstructionObj constructByClassCode( int backingClassCode ) {
		IGiKbGelInstructionObj obj = null;
		if( backingClassCode == IGiKbGelInstruction.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getGelInstructionTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelIterator.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelIteratorTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelSpreadTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelPop.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelPopTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelPrefixLine.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelPrefixLineTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelReference.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelReferenceTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelCall.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelCallTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelSequence.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelSequenceTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelExecutable.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelExecutableTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelSwitch.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelSwitchTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelBoilerplate.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelBoilerplateTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelError.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelErrorTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelBuiltin.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelBuiltinTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelConstrainTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelCounter.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelCounterTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelExpansion.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelExpansionTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGelModifier.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGelModifierTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbGelInstructionObj realiseGelInstruction( IGiKbGelInstructionObj Obj ) {
		IGiKbGelInstructionObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelInstructionObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelInstructionObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.remove( keepObj.getPKey() );
					if( mapGelCacheIdx.size() <= 0 ) {
						indexByGelCacheIdx.remove( keyGelCacheIdx );
					}
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.remove( keepObj.getPKey() );
					if( mapChainIdx.size() <= 0 ) {
						indexByChainIdx.remove( keyChainIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelInstruction != null ) {
				allGelInstruction.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelInstruction != null ) {
				allGelInstruction.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelInstructionObj createGelInstruction( IGiKbGelInstructionObj Obj ) {
		IGiKbGelInstructionObj obj = Obj;
		IGiKbGelInstruction rec = obj.getGelInstructionRec();
		schema.getGiKbBackingStore().getTableGelInstruction().createGelInstruction(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelInstructionObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelInstructionObj readGelInstruction( IGiKbGelInstructionPKey pkey ) {
		return( readGelInstruction( pkey, false ) );
	}

	@Override
	public IGiKbGelInstructionObj readGelInstruction( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelInstructionObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelInstruction readRec = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelInstructionObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelInstructionObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelInstructionObj readGelInstruction( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelInstruction( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelInstructionObj readGelInstruction( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelInstructionObj obj = null;
		IGiKbGelInstruction readRec = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelInstructionObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelInstructionObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelInstructionObj readCachedGelInstruction( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelInstructionObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelInstruction( IGiKbGelInstructionObj obj )
	{
		final String S_ProcName = "GiKbGelInstructionTableObj.reallyDeepDisposeGelInstruction() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelInstructionObj existing = readCachedGelInstruction( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGelInstructionByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		keyGelCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGelCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		IGiKbGelInstructionByChainIdxKey keyChainIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		keyChainIdx.setOptionalChainInstTenantId( existing.getOptionalChainInstTenantId() );
		keyChainIdx.setOptionalChainInstGelCacheId( existing.getOptionalChainInstGelCacheId() );
		keyChainIdx.setOptionalChainInstGelInstId( existing.getOptionalChainInstGelInstId() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByGelCacheIdx != null ) {
			if( indexByGelCacheIdx.containsKey( keyGelCacheIdx ) ) {
				indexByGelCacheIdx.get( keyGelCacheIdx ).remove( pkey );
				if( indexByGelCacheIdx.get( keyGelCacheIdx ).size() <= 0 ) {
					indexByGelCacheIdx.remove( keyGelCacheIdx );
				}
			}
		}

		if( indexByChainIdx != null ) {
			if( indexByChainIdx.containsKey( keyChainIdx ) ) {
				indexByChainIdx.get( keyChainIdx ).remove( pkey );
				if( indexByChainIdx.get( keyChainIdx ).size() <= 0 ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeGelInstruction( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelInstructionObj obj = readCachedGelInstruction( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelInstructionObj lockGelInstruction( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelInstructionObj locked = null;
		IGiKbGelInstruction lockRec = schema.getGiKbBackingStore().getTableGelInstruction().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelInstructionObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelInstructionObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelInstruction", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelInstructionObj> readAllGelInstruction() {
		return( readAllGelInstruction( false ) );
	}

	@Override
	public List<IGiKbGelInstructionObj> readAllGelInstruction( boolean forceRead ) {
		final String S_ProcName = "readAllGelInstruction";
		if( ( allGelInstruction == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelInstructionObj>();
			allGelInstruction = map;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readAllDerived( null );
			IGiKbGelInstruction rec;
			IGiKbGelInstructionObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelInstructionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelInstructionObj realised = (IGiKbGelInstructionObj)obj.realise();
			}
		}
		int len = allGelInstruction.size();
		IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
		Iterator<IGiKbGelInstructionObj> valIter = allGelInstruction.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			@Override
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelInstructionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelInstructionObj> readCachedAllGelInstruction() {
		final String S_ProcName = "readCachedAllGelInstruction";
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>();
		if( allGelInstruction != null ) {
			int len = allGelInstruction.size();
			IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
			Iterator<IGiKbGelInstructionObj> valIter = allGelInstruction.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGelInstructionObj readGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelInstructionByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelInstructionObj readGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelInstructionObj obj = readGelInstruction( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelInstructionObj> readGelInstructionByTenantIdx( long TenantId )
	{
		return( readGelInstructionByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelInstructionObj> readGelInstructionByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelInstructionByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelInstructionObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelInstructionObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelInstructionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelInstructionObj realised = (IGiKbGelInstructionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
		Iterator<IGiKbGelInstructionObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			@Override
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelInstructionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelInstructionObj> readGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelInstructionByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelInstructionObj> readGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelInstructionByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelInstructionObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelInstructionObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelInstructionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelInstructionObj realised = (IGiKbGelInstructionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
		Iterator<IGiKbGelInstructionObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			@Override
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelInstructionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelInstructionObj> readGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelInstructionByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelInstructionObj> readGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelInstructionByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelInstructionObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelInstructionObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelInstructionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelInstructionObj realised = (IGiKbGelInstructionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
		Iterator<IGiKbGelInstructionObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			@Override
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelInstructionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelInstructionObj readCachedGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelInstructionObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelInstruction( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelInstructionObj> readCachedGelInstructionByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelInstructionByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
				Iterator<IGiKbGelInstructionObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGelInstructionObj obj;
			Iterator<IGiKbGelInstructionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			@Override
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelInstructionObj> readCachedGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelInstructionByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
				Iterator<IGiKbGelInstructionObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGelInstructionObj obj;
			Iterator<IGiKbGelInstructionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			@Override
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelInstructionObj> readCachedGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelInstructionByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelInstructionObj> arrayList = new ArrayList<IGiKbGelInstructionObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelInstructionObj arr[] = new IGiKbGelInstructionObj[len];
				Iterator<IGiKbGelInstructionObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGelInstructionObj obj;
			Iterator<IGiKbGelInstructionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelInstructionObj> cmp = new Comparator<IGiKbGelInstructionObj>() {
			@Override
			public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelInstructionObj obj = readCachedGelInstructionByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelInstructionByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelInstructionByTenantIdx";
		IGiKbGelInstructionObj obj;
		List<IGiKbGelInstructionObj> arrayList = readCachedGelInstructionByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelInstructionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelInstructionByGelCacheIdx";
		IGiKbGelInstructionObj obj;
		List<IGiKbGelInstructionObj> arrayList = readCachedGelInstructionByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelInstructionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelInstructionByChainIdx";
		IGiKbGelInstructionObj obj;
		List<IGiKbGelInstructionObj> arrayList = readCachedGelInstructionByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelInstructionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelInstructionObj updateGelInstruction( IGiKbGelInstructionObj Obj ) {
		IGiKbGelInstructionObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelInstruction().updateGelInstruction( null,
			Obj.getGelInstructionRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().getClassCode() ) {
			obj = (IGiKbGelInstructionObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelInstruction( IGiKbGelInstructionObj Obj ) {
		IGiKbGelInstructionObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelInstruction().deleteGelInstruction( null,
			obj.getGelInstructionRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelInstructionObj obj = readGelInstruction(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelInstructionEditObj editObj = (IGiKbGelInstructionEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelInstructionEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeGelInstructionByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelInstructionByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelInstructionObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelInstruction().deleteGelInstructionByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelInstructionObj> iter = dict.values().iterator();
			IGiKbGelInstructionObj obj;
			List<IGiKbGelInstructionObj> toForget = new LinkedList<IGiKbGelInstructionObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelInstruction().deleteGelInstructionByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelInstructionByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelInstructionObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelInstruction().deleteGelInstructionByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelInstructionObj> iter = dict.values().iterator();
			IGiKbGelInstructionObj obj;
			List<IGiKbGelInstructionObj> toForget = new LinkedList<IGiKbGelInstructionObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGelCacheIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelInstruction().deleteGelInstructionByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelInstructionByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelInstructionObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelInstructionObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelInstruction().deleteGelInstructionByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelInstructionObj> iter = dict.values().iterator();
			IGiKbGelInstructionObj obj;
			List<IGiKbGelInstructionObj> toForget = new LinkedList<IGiKbGelInstructionObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByChainIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelInstruction().deleteGelInstructionByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelInstructionByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}
}
